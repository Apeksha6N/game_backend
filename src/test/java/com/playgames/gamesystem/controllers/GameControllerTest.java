package com.playgames.gamesystem.controllers;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.playgames.gamesystem.dto.GameDto;
import com.playgames.gamesystem.services.GameService;

@WebMvcTest(GameController.class)
public class GameControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private GameService gameService;

	@Autowired
	private ObjectMapper objectMapper; // For JSON serialization

	@Test
	public void shouldReturnAllGames() throws Exception {
		GameDto GameDto = new GameDto();
		GameDto.setId("1");
		GameDto.setName("Super Mario");
		GameDto.setDescription("Classic GameDto");
		GameDto.setPrice(29.99);

		when(gameService.findAll()).thenReturn(List.of(GameDto));

		mockMvc.perform(get("/games")).andExpect(status().isOk()).andExpect(jsonPath("$[0].name").value("Super Mario"))
				.andExpect(jsonPath("$[0].description").value("Classic GameDto"))
				.andExpect(jsonPath("$[0].price").value(29.99));
	}

	@Test
	public void shouldReturnGameById() throws Exception {
		GameDto GameDto = new GameDto();
		GameDto.setId("1");
		GameDto.setName("Super Mario");
		GameDto.setDescription("Classic GameDto");
		GameDto.setPrice(29.99);

		when(gameService.findById("1")).thenReturn(GameDto);

		mockMvc.perform(get("/games/1")).andExpect(status().isOk()).andExpect(jsonPath("$.name").value("Super Mario"))
				.andExpect(jsonPath("$.description").value("Classic GameDto")).andExpect(jsonPath("$.price").value(29.99));
	}

	@Test
	public void shouldCreateGame() throws Exception {
		GameDto GameDto = new GameDto();
		GameDto.setName("Zelda");
		GameDto.setDescription("Adventure GameDto");
		GameDto.setPrice(39.99);

		GameDto savedGame = new GameDto();
		savedGame.setId("123");
		savedGame.setName("Zelda");
		savedGame.setDescription("Adventure GameDto");
		savedGame.setPrice(39.99);

		when(gameService.create(any(GameDto.class))).thenReturn(savedGame);

		mockMvc.perform(
				post("/games").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(GameDto)))
				.andExpect(status().isOk()).andExpect(jsonPath("$.id").value("123"))
				.andExpect(jsonPath("$.name").value("Zelda"))
				.andExpect(jsonPath("$.description").value("Adventure GameDto"))
				.andExpect(jsonPath("$.price").value(39.99));
	}

	@Test
	public void shouldUpdateGame() throws Exception {
		GameDto updatedGame = new GameDto();
		updatedGame.setId("1");
		updatedGame.setName("Zelda Updated");
		updatedGame.setDescription("Updated Adventure GameDto");
		updatedGame.setPrice(49.99);

		when(gameService.update(eq("1"), any(GameDto.class))).thenReturn(updatedGame);

		mockMvc.perform(put("/games/1").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(updatedGame))).andExpect(status().isOk())
				.andExpect(jsonPath("$.name").value("Zelda Updated"))
				.andExpect(jsonPath("$.description").value("Updated Adventure GameDto"))
				.andExpect(jsonPath("$.price").value(49.99));
	}

	@Test
	public void shouldDeleteGame() throws Exception {
		when(gameService.delete("1")).thenReturn(true);

		mockMvc.perform(delete("/games/1")).andExpect(status().isOk());
	}

}
