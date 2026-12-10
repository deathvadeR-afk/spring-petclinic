/*
 * Copyright 2012-2025 the original author or authors.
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

import java.time.LocalDate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PetTests {

	@Test
	@DisplayName("[QP-QPPETCL-4-1] returns one year fewer on the day before the birthday")
	void returnsOneYearFewerOnDayBeforeBirthday() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2018, 6, 15));

		assertEquals(4, pet.getAgeInYears(LocalDate.of(2023, 6, 14)));
	}

	@Test
	@DisplayName("[QP-QPPETCL-4-2] counts the birthday itself as a complete year")
	void countsBirthdayItselfAsCompleteYear() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2018, 6, 15));

		assertEquals(5, pet.getAgeInYears(LocalDate.of(2023, 6, 15)));
	}

	@Test
	@DisplayName("[QP-QPPETCL-4-3] returns 0 for a leap-day birth date on 2021-02-28")
	void returnsZeroForLeapDayBirthOnFebruary28NonLeapYear() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2020, 2, 29));

		assertEquals(0, pet.getAgeInYears(LocalDate.of(2021, 2, 28)));
	}

	@Test
	@DisplayName("[QP-QPPETCL-4-4] returns 1 for a leap-day birth date on 2021-03-01")
	void returnsOneForLeapDayBirthOnMarch1NonLeapYear() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2020, 2, 29));

		assertEquals(1, pet.getAgeInYears(LocalDate.of(2021, 3, 1)));
	}

	@Test
	@DisplayName("[QP-QPPETCL-4-5] returns 4 for a leap-day birth date on 2024-02-29")
	void returnsFourForLeapDayBirthOnLeapDay() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2020, 2, 29));

		assertEquals(4, pet.getAgeInYears(LocalDate.of(2024, 2, 29)));
	}

	@Test
	@DisplayName("[QP-QPPETCL-4-6] returns 0 for a leap-day birth date on the birth date itself")
	void returnsZeroForLeapDayBirthOnBirthDate() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2020, 2, 29));

		assertEquals(0, pet.getAgeInYears(LocalDate.of(2020, 2, 29)));
	}

	@Test
	@DisplayName("[QP-QPPETCL-4-7] returns null when the pet has no birth date")
	void returnsNullWhenPetHasNoBirthDate() {
		Pet pet = new Pet();

		assertNull(pet.getAgeInYears(LocalDate.of(2023, 6, 15)));
	}

	@Test
	@DisplayName("[QP-QPPETCL-4-8] rejects a null onDate for a pet with a birth date")
	void rejectsNullOnDateForPetWithBirthDate() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2018, 6, 15));

		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> pet.getAgeInYears(null));
		assertEquals("onDate must not be null", ex.getMessage());
	}

	@Test
	@DisplayName("[QP-QPPETCL-4-9] rejects an onDate before the birth date")
	void rejectsOnDateBeforeBirthDate() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2020, 2, 29));

		LocalDate onDate = LocalDate.of(2020, 2, 28);
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> pet.getAgeInYears(onDate));
		assertEquals("onDate must not be before the birth date", ex.getMessage());
	}

}
