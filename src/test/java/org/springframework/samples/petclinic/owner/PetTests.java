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

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.LocalDate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PetTests {

	@Test
	@DisplayName("[QP-SMPET-13-1] returns 0 the day before the first birthday after a leap-day birth")
	void ageInYearsIsZeroOnDayBeforeFirstLeapDayAnniversary() throws Throwable {
		Pet pet = petBornOn(LocalDate.of(2020, 2, 29));

		assertEquals(0, ageInYears(pet, LocalDate.of(2021, 2, 28)));
	}

	@Test
	@DisplayName("[QP-SMPET-13-2] returns 1 the day after a leap-day birthday in a non-leap year")
	void ageInYearsIsOneOnDayAfterLeapDayBirthdayInNonLeapYear() throws Throwable {
		Pet pet = petBornOn(LocalDate.of(2020, 2, 29));

		assertEquals(1, ageInYears(pet, LocalDate.of(2021, 3, 1)));
	}

	@Test
	@DisplayName("[QP-SMPET-13-3] returns 4 on the leap day four years after a leap-day birth")
	void ageInYearsIsFourOnLeapDayFourYearsAfterLeapDayBirth() throws Throwable {
		Pet pet = petBornOn(LocalDate.of(2020, 2, 29));

		assertEquals(4, ageInYears(pet, LocalDate.of(2024, 2, 29)));
	}

	@Test
	@DisplayName("[QP-SMPET-13-4] returns 0 on the birth date itself for a leap-day birth")
	void ageInYearsIsZeroOnLeapDayBirthDate() throws Throwable {
		Pet pet = petBornOn(LocalDate.of(2020, 2, 29));

		assertEquals(0, ageInYears(pet, LocalDate.of(2020, 2, 29)));
	}

	@Test
	@DisplayName("[QP-SMPET-13-5] rejects a date before the birth date with the birth-date message")
	void ageInYearsRejectsDateBeforeBirthDate() {
		Pet pet = petBornOn(LocalDate.of(2020, 2, 29));

		LocalDate onDate = LocalDate.of(2020, 2, 28);
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> ageInYears(pet, onDate));
		assertEquals("onDate must not be before the birth date", ex.getMessage());
	}

	@Test
	@DisplayName("[QP-SMPET-13-6] returns 4 the day before the fifth birthday")
	void ageInYearsIsFourOnDayBeforeFifthBirthday() throws Throwable {
		Pet pet = petBornOn(LocalDate.of(2018, 6, 15));

		assertEquals(4, ageInYears(pet, LocalDate.of(2023, 6, 14)));
	}

	@Test
	@DisplayName("[QP-SMPET-13-7] returns 5 on the birthday itself")
	void ageInYearsIsFiveOnFifthBirthday() throws Throwable {
		Pet pet = petBornOn(LocalDate.of(2018, 6, 15));

		assertEquals(5, ageInYears(pet, LocalDate.of(2023, 6, 15)));
	}

	@Test
	@DisplayName("[QP-SMPET-13-8] returns null when the pet has no birth date")
	void ageInYearsIsNullWhenPetHasNoBirthDate() throws Throwable {
		Pet pet = new Pet();

		assertNull(ageInYears(pet, LocalDate.of(2023, 6, 15)));
	}

	@Test
	@DisplayName("[QP-SMPET-13-9] rejects a null date with the null-date message")
	void ageInYearsRejectsNullDate() {
		Pet pet = petBornOn(LocalDate.of(2018, 6, 15));

		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> ageInYears(pet, null));
		assertEquals("onDate must not be null", ex.getMessage());
	}

	private static Pet petBornOn(LocalDate birthDate) {
		Pet pet = new Pet();
		pet.setBirthDate(birthDate);
		return pet;
	}

	// Reflective call, so this class compiles before Pet.getAgeInYears exists.
	private static Integer ageInYears(Pet pet, LocalDate onDate) throws Throwable {
		Method method = Pet.class.getMethod("getAgeInYears", LocalDate.class);
		try {
			return (Integer) method.invoke(pet, onDate);
		}
		catch (InvocationTargetException ex) {
			throw ex.getCause();
		}
	}

}
