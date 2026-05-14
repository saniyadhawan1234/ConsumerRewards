package com.retailer.ConsumerRewards;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ConsumerRewardsApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	/**
	 * Tests successful retrieval of rewards data.
	 */
	@Test
	void testGetRewardsSuccess() throws Exception {

		mockMvc.perform(get("/rewards"))

				.andExpect(status().isOk())

				.andExpect(jsonPath("$").isArray())

				.andExpect(jsonPath("$[0].consumerId").exists())
				.andExpect(jsonPath("$[0].month").exists())

				.andExpect(jsonPath("$[0].totalRewards").exists());
	}

	/**
	 * Tests invalid endpoint behavior.
	 */
	@Test
	void testInvalidEndpoint() throws Exception {

		mockMvc.perform(get("/invalid-url"))

				.andExpect(status().isNotFound());
	}


	/**
	 * Tests unsupported HTTP method.
	 */
	@Test
	void testPostMethodNotAllowed() throws Exception {

		mockMvc.perform(
						org.springframework.test.web.servlet.request.MockMvcRequestBuilders
								.post("/rewards"))

				.andExpect(status().isMethodNotAllowed());
	}



}
