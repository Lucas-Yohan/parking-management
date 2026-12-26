package com.lyalencar.parking_management;


import com.lyalencar.parking_management.web.dto.UserCreateDto;
import com.lyalencar.parking_management.web.dto.UserPasswordDto;
import com.lyalencar.parking_management.web.dto.UserResponseDto;
import com.lyalencar.parking_management.web.exception.ErrorMessage;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Sql(scripts = "/sql/users/user-insert.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
@Sql(scripts = "/sql/users/user-delete.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
class UserIt {

	@Autowired
	MockMvc mockMvc;

	@Autowired
	ObjectMapper objectMapper;

	@Test
	void createUser_WithValidUsernameAndPassword_ReturnStatusCode201() throws Exception {
		UserCreateDto dto = new UserCreateDto("tody@email.com", "123456");

		MvcResult result = mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(dto)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").isNotEmpty())
				.andExpect(jsonPath("$.username").value("tody@email.com"))
				.andExpect(jsonPath("$.role").value("CLIENT"))
				.andReturn();

		UserResponseDto responseDto = objectMapper.readValue(
				result.getResponse().getContentAsString(),
				UserResponseDto.class
		);

		assertThat(responseDto).isNotNull();
		assertThat(responseDto.getId()).isNotNull();
		assertThat(responseDto.getUsername()).isEqualTo("tody@email.com");
		assertThat(responseDto.getRole()).isEqualTo("CLIENT");
	}

	@Test
	void createUser_WithInvalidUsernameAndPassword_ReturnStatusCode422() throws Exception {
		UserCreateDto dto = new UserCreateDto("", "123456");

		MvcResult result = mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(dto)))
				.andExpect(status().isUnprocessableContent())
				.andReturn();

		ErrorMessage responseDto = objectMapper.readValue(
				result.getResponse().getContentAsString(),
				ErrorMessage.class
		);

		assertThat(responseDto).isNotNull();
		assertThat(responseDto.getStatus()).isEqualTo(422);

		dto = new UserCreateDto("tody@email.com", "1234");

		result = mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(dto)))
				.andExpect(status().isUnprocessableContent())
				.andReturn();

		responseDto = objectMapper.readValue(
				result.getResponse().getContentAsString(),
				ErrorMessage.class
		);

		assertThat(responseDto).isNotNull();
		assertThat(responseDto.getStatus()).isEqualTo(422);

		dto = new UserCreateDto("tody@email.com", "1234567");

		result = mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(dto)))
				.andExpect(status().isUnprocessableContent())
				.andReturn();

		responseDto = objectMapper.readValue(
				result.getResponse().getContentAsString(),
				ErrorMessage.class
		);

		assertThat(responseDto).isNotNull();
		assertThat(responseDto.getStatus()).isEqualTo(422);
	}

	@Test
	void createUser_WithRepeatedUsername_ReturnStatusCode409() throws Exception {
		UserCreateDto dto = new UserCreateDto("ana@email.com", "123456");

		MvcResult result = mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(dto)))
				.andExpect(status().isConflict())
				.andReturn();

		ErrorMessage responseDto = objectMapper.readValue(
				result.getResponse().getContentAsString(),
				ErrorMessage.class
		);

		assertThat(responseDto).isNotNull();
		assertThat(responseDto.getStatus()).isEqualTo(409);
	}

	@Test
	void findUser_WithExistentId_ReturnStatusCode200() throws Exception {
		MvcResult result = mockMvc.perform(get("/users/{id}", 100))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(100))
				.andExpect(jsonPath("$.username").value("ana@email.com"))
				.andExpect(jsonPath("$.role").value("ADMIN"))
				.andReturn();

		UserResponseDto responseDto = objectMapper.readValue(
				result.getResponse().getContentAsString(),
				UserResponseDto.class
		);

		assertThat(responseDto).isNotNull();
		assertThat(responseDto.getId()).isEqualTo(100L);
		assertThat(responseDto.getUsername()).isEqualTo("ana@email.com");
		assertThat(responseDto.getRole()).isEqualTo("ADMIN");
	}

	@Test
	void findUser_WithInexistentId_ReturnStatusCode404() throws Exception {
		MvcResult result = mockMvc.perform(get("/users/{id}", 999))
				.andExpect(status().isNotFound())
				.andReturn();

		ErrorMessage responseDto = objectMapper.readValue(
				result.getResponse().getContentAsString(),
				ErrorMessage.class
		);

		assertThat(responseDto).isNotNull();
		assertThat(responseDto.getStatus()).isEqualTo(404);
	}

	@Test
	void updatePassword_WithValidUser_ReturnStatusCode204() throws Exception {
		UserPasswordDto dto = new UserPasswordDto("123456", "101010", "101010");

		mockMvc.perform(patch("/users/{id}", 100)
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(dto)))
				.andExpect(status().isNoContent());
	}

	@Test
	void updatePassword_WithInexistentId_ReturnStatusCode404() throws Exception {
		UserPasswordDto dto = new UserPasswordDto("123456", "101010", "101010");

		MvcResult result = mockMvc.perform(patch("/users/{id}", 999)
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(dto)))
				.andExpect(status().isNotFound())
				.andReturn();

		ErrorMessage responseDto = objectMapper.readValue(
				result.getResponse().getContentAsString(),
				ErrorMessage.class
		);

		assertThat(responseDto).isNotNull();
		assertThat(responseDto.getStatus()).isEqualTo(404);
	}

	@Test
	void updatePassword_WithInvalidFields_ReturnStatusCode422() throws Exception {
		UserPasswordDto dto = new UserPasswordDto("", "", "");

		MvcResult result = mockMvc.perform(patch("/users/{id}", 100)
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(dto)))
				.andExpect(status().isUnprocessableContent())
				.andReturn();

		ErrorMessage responseDto = objectMapper.readValue(
				result.getResponse().getContentAsString(),
				ErrorMessage.class
		);

		assertThat(responseDto).isNotNull();
		assertThat(responseDto.getStatus()).isEqualTo(422);

		dto = new UserPasswordDto("123456", "1010100", "1010100");

		result = mockMvc.perform(patch("/users/{id}", 100)
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(dto)))
				.andExpect(status().isUnprocessableContent())
				.andReturn();

		responseDto = objectMapper.readValue(
				result.getResponse().getContentAsString(),
				ErrorMessage.class
		);

		assertThat(responseDto).isNotNull();
		assertThat(responseDto.getStatus()).isEqualTo(422);

		dto = new UserPasswordDto("123456", "10101", "10101");

		result = mockMvc.perform(patch("/users/{id}", 100)
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(dto)))
				.andExpect(status().isUnprocessableContent())
				.andReturn();

		responseDto = objectMapper.readValue(
				result.getResponse().getContentAsString(),
				ErrorMessage.class
		);

		assertThat(responseDto).isNotNull();
		assertThat(responseDto.getStatus()).isEqualTo(422);
	}

	@Test
	void updatePassword_PasswordsDoesNotMatch_ReturnStatusCode400() throws Exception {
		UserPasswordDto dto = new UserPasswordDto("654321", "101010", "101010");

		MvcResult result = mockMvc.perform(patch("/users/{id}", 100)
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(dto)))
				.andExpect(status().isBadRequest())
				.andReturn();

		ErrorMessage responseDto = objectMapper.readValue(
				result.getResponse().getContentAsString(),
				ErrorMessage.class
		);

		assertThat(responseDto).isNotNull();
		assertThat(responseDto.getStatus()).isEqualTo(400);
	}

	@Test
	void findAllUsers_ReturnStatusCode200() throws Exception {
		MvcResult result = mockMvc.perform(get("/users"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$").isArray())
				.andExpect(jsonPath("$").isNotEmpty())
				.andExpect(jsonPath("$[0].id").isNotEmpty())
				.andExpect(jsonPath("$[0].username").isNotEmpty())
				.andExpect(jsonPath("$[0].role").isNotEmpty())
				.andReturn();

		List<UserResponseDto> responseDto = objectMapper.readValue(
				result.getResponse().getContentAsString(),
				new TypeReference<List<UserResponseDto>>() {}
		);

		assertThat(responseDto).isNotNull();
		assertThat(responseDto.getFirst().getId()).isEqualTo(100L);
		assertThat(responseDto.getFirst().getUsername()).isEqualTo("ana@email.com");
		assertThat(responseDto.getFirst().getRole()).isEqualTo("ADMIN");
	}
}