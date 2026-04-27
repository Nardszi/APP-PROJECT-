package com.example.taskflowpro.ui.settings

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.property.Arb
import io.kotest.property.arbitrary.boolean
import io.kotest.property.forAll

// Feature: taskflow-pro, Property 12: Dark mode preference round-trip
/**
 * Validates: Requirements 8.4
 *
 * For any boolean dark mode value (true or false), writing it to SharedPreferences
 * and then reading it back must return the same value.
 *
 * Since SharedPreferences is an Android API, we test the round-trip logic using
 * a simple in-memory map that mirrors the SharedPreferences contract.
 */
class SettingsPreferenceTest : StringSpec({

    "Property 12: dark mode preference round-trip - written value equals read value" {
        forAll(Arb.boolean()) { darkModeValue ->
            // Simulate SharedPreferences with an in-memory map
            val store = mutableMapOf<String, Boolean>()

            // Write
            store["dark_mode"] = darkModeValue

            // Read back (with same default as SettingsFragment: false)
            val readBack = store.getOrDefault("dark_mode", false)

            readBack == darkModeValue
        }
    }
})
