/*
 * Copyright 2012-2024 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.samples.petclinic.owner;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Test class for {@link Pet}
 */
class PetTests {

	@Test
	@DisplayName("[QP-QPPETCL-2-1] returns 4 the day before a pet's fifth birthday")
	void getAgeInYearsReturnsFourTheDayBeforeFifthBirthday() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2018, 6, 15));

		assertEquals(4, pet.getAgeInYears(LocalDate.of(2023, 6, 14)).intValue());
	}

	@Test
	@DisplayName("[QP-QPPETCL-2-2] returns 5 on a pet's fifth birthday")
	void getAgeInYearsReturnsFiveOnFifthBirthday() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2018, 6, 15));

		assertEquals(5, pet.getAgeInYears(LocalDate.of(2023, 6, 15)).intValue());
	}

	@Test
	@DisplayName("[QP-QPPETCL-2-3] returns 0 on the birth date itself")
	void getAgeInYearsReturnsZeroOnBirthDate() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2020, 2, 29));

		assertEquals(0, pet.getAgeInYears(LocalDate.of(2020, 2, 29)).intValue());
	}

	@Test
	@DisplayName("[QP-QPPETCL-2-4] returns 0 on 28 February in the year after a 29 February birth")
	void getAgeInYearsReturnsZeroOnFebruary28AfterLeapDayBirth() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2020, 2, 29));

		assertEquals(0, pet.getAgeInYears(LocalDate.of(2021, 2, 28)).intValue());
	}

	@Test
	@DisplayName("[QP-QPPETCL-2-5] returns 1 on 1 March in the year after a 29 February birth")
	void getAgeInYearsReturnsOneOnMarch1AfterLeapDayBirth() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2020, 2, 29));

		assertEquals(1, pet.getAgeInYears(LocalDate.of(2021, 3, 1)).intValue());
	}

	@Test
	@DisplayName("[QP-QPPETCL-2-6] returns 4 on 29 February four years after a 29 February birth")
	void getAgeInYearsReturnsFourOnLeapDayFourYearsLater() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2020, 2, 29));

		assertEquals(4, pet.getAgeInYears(LocalDate.of(2024, 2, 29)).intValue());
	}

	@Test
	@DisplayName("[QP-QPPETCL-2-7] throws when the date is before the birth date")
	void getAgeInYearsThrowsWhenDateIsBeforeBirthDate() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2020, 2, 29));

		LocalDate onDate = LocalDate.of(2020, 2, 28);
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> pet.getAgeInYears(onDate));
		assertEquals("onDate must not be before the birth date", ex.getMessage());
	}

	@Test
	@DisplayName("[QP-QPPETCL-2-8] throws when the date is null for a pet with a birth date")
	void getAgeInYearsThrowsWhenDateIsNull() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2020, 2, 29));

		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> pet.getAgeInYears(null));
		assertEquals("onDate must not be null", ex.getMessage());
	}

	@Test
	@DisplayName("[QP-QPPETCL-2-9] returns null when the pet has no birth date")
	void getAgeInYearsReturnsNullWhenPetHasNoBirthDate() {
		Pet pet = new Pet();

		assertNull(pet.getAgeInYears(LocalDate.of(2023, 6, 15)));
	}

}
