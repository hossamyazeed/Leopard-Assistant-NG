package com.bydassistantng.vehicle

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Every example in `docs/leopard5-voice-guide.md` must name a (family, setting, value) the registry resolves to the
 * command and the number the guide says — this test and the guide carry the same table, so the two cannot drift. */
class Leopard5VoiceGuideTest {
    private data class Example(val family: String, val setting: String, val value: String, val command: String, val sent: Int)

    private val examples = listOf(
        // Sunroof and sunshade.
        Example("sunroof", "state", "open", "sunroof", 100),
        Example("sunroof", "state", "close", "sunroof", 0),
        Example("sunroof", "openPercent", "50", "sunroof.openPercent", 50),
        Example("sunshade", "state", "open", "sunshade", 100),
        Example("sunshade", "state", "close", "sunshade", 0),
        // Charge port and trunk.
        Example("charging", "flap", "open", "charging.flap", 1),
        Example("charging", "flap", "close", "charging.flap", 2),
        Example("charging", "portLock", "lock", "charging.portLock", 1),
        Example("charging", "portLock", "unlock", "charging.portLock", 2),
        Example("trunk", "height", "80", "trunk.height", 80),
        Example("trunk", "state", "open", "trunk", 1),
        // Wipers.
        Example("wiper", "front", "on", "wiper.front", 2),
        Example("wiper", "front", "off", "wiper.front", 1),
        Example("wiper", "frontClean", "clean", "wiper.frontClean", 1),
        Example("wiper", "rearClean", "clean", "wiper.rearClean", 1),
        // Climate.
        Example("ac", "extremeCool", "on", "ac.extremeCool", 1),
        Example("ac", "extremeCool", "off", "ac.extremeCool", 0),
        Example("ac", "extremeHeat", "on", "ac.extremeHeat", 1),
        Example("ac", "extremeHeat", "off", "ac.extremeHeat", 0),
        Example("ac", "cleanAir", "on", "ac.cleanAir", 1),
        // Cabin reading lights.
        Example("cabin", "frontReading", "on", "cabin.frontReading", 1),
        Example("cabin", "frontReading", "off", "cabin.frontReading", 2),
        Example("cabin", "middleReading", "on", "cabin.middleReading", 1),
        Example("cabin", "rearReading", "on", "cabin.rearReading", 1),
        // Exterior lights and the head-up display.
        Example("lights", "frontFog", "on", "lights.frontFog", 1),
        Example("lights", "rearFog", "on", "lights.rearFog", 1),
        Example("lights", "auto", "on", "lights.auto", 1),
        Example("lights", "unlockWelcome", "on", "lights.unlockWelcome", 1),
        Example("lights", "lockWelcome", "off", "lights.lockWelcome", 2),
        Example("hud", "state", "on", "hud", 2),
        Example("hud", "state", "off", "hud", 1),
    )

    @Test
    fun everyExampleInTheVoiceGuideResolves() {
        for (example in examples) {
            val found = VehicleCommandRegistry.resolve(example.family, example.setting)
            assertTrue("${example.family} · ${example.setting}: $found", found is CommandLookup.Found)
            val command = (found as CommandLookup.Found).command
            assertEquals(example.command, command.id)
            assertEquals("${example.command}: value '${example.value}'", example.sent, VehicleCommandRegistry.resolveValue(command, example.value))
        }
    }
}
