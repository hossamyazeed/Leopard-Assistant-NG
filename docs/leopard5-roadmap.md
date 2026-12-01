# Leopard 5 — more vehicle functions, ranked

The car's own table (`car-functions.md`, dumped from the head unit on 2026-11-30) names **2,897 writable
features**. The app exposes 75 commands across 18 families as of 1.4.0-beta.3. This is the roadmap for the rest,
in the order it should be done, and why.

Ranking rule: **daily voice value × reachability when you need it × reversibility × availability of a paired
read-back × risk.** The assistant runs on the head unit with the cabin microphone — it cannot be spoken to while
you are away from the car. Functions whose natural moment is outside the car (find-car flash, anything remote)
rank below functions used from the seat. Everything in a blocked domain (adas, motor, engine, gearbox, radar,
security, power) is out; so are sentry, valet, parking radar, remote control, DTC/test/OTA groups and drone
features (toy controls, security-adjacent, or unreachable).

## Values caveat

The feature numbers and names come straight from the car's table and are checked against it at runtime
(`FeatureNameCheck`). What the car's *table* does not record is which number each control takes for `open`,
`on`, `off` and so on. Where a value had been observed on the car (sunroof, windows, fridge, seats, A/C service)
the registry carries it; for the entries marked **awaiting on-car check** below the encodings are best guesses
in the car's usual conventions (Light device switches `on`=1 `off`=2, Setting/AC switches `on`=2 `off`=1 or
`on`=1 `off`=0, trunk-style `open`=1 … `close`=3, percent 0–100). The on-car pass corrects them the way the
sunroof was corrected in 1.4.0-beta.2.

## Tier 1 — implemented in 1.4.0-beta.3, awaiting the on-car check

| # | command id(s) | car feature (setter → read-back) | device | status |
| -: | --- | --- | --- | --- |
| 1 | `charging.flap` | `SPECIAL_CHARGING_COVER_CONTROL_SET` 850444338 → none found | Special 1049 | awaiting on-car check |
| 2 | `charging.portLock` | `CHARGING_DM_CHARGING_PORT_LOCK_SET` 850444352 → `CHARGING_CHARGE_PORT_LOCK_REBACK` 1228931082 | Charging 1009 | awaiting on-car check |
| 3 | `trunk.height` | `BODYWORK_BACKDOOR_POSITION_OPEN_HEIGHT_SET` 1276211248 → `BODYWORK_BACKDOOR_POSITION_FEEDBACK` 1074790456 (0–100 %) | Bodywork 1001 | awaiting on-car check |
| 4 | `wiper.front`, `wiper.frontClean`, `wiper.rearClean` | `SETTING_FRONT_WIPER_VOICE_CONTROL_SET` 1276178496; clean 1276178502; rear clean 1276178503 → no matching read-back (the rain speed state is not the on/off word) | Setting 1023 | awaiting on-car check |
| 5 | `ac.extremeCool`, `ac.extremeHeat` | `AC_EXTREME_COOL_STATUS_SET` 1324367926 → 680526316; heat 1324367936 → 680526318 | Ac 1000 | awaiting on-car check |
| 6 | `ac.cleanAir` | `AC_AUTO_CLEAN_AIR_SET` 1337982992 → `AC_AUTO_CLEAN_AIR` 1301291046 | Ac 1000 | awaiting on-car check |
| 7 | `cabin.frontReading`, `cabin.middleReading`, `cabin.rearReading` | `LIGHT_LF/LM/LR_READ_LIGHT_SWITCH_SET` 455081992 / 455081996 / 455082004 → 1071644682 / 1071644686 / 1071644694 | Light 1004 | awaiting on-car check |
| 8 | `lights.frontFog`, `lights.rearFog` | `LIGHT_FRONT_FOG_LIGHT_SET` 871366675 → 321912846; rear 871366667 → 321912847 | Light 1004 | awaiting on-car check |
| 9 | `lights.auto` | `LIGHT_AUTOMATIC_LIGHT_MODE_SET` 850448400 → 1003487686 | Light 1004 | awaiting on-car check |
| 10 | `lights.lockWelcome`, `lights.unlockWelcome` | `LIGHTS_LOCK_WELCOME_SWITCH_SET` 1324634172 → 984612928; unlock 1324634170 → 984612926 | Light 1004 | awaiting on-car check |
| 11 | `hud` | `SET_HUD_SWITCH_SET` 1276174371 → `SET_HUD_SWITCH_STATUS_FEEDBACK` 951058460 | Setting 1023 | awaiting on-car check |

Two decisions made while implementing:

- **The Charging device type is 1009**, resolved from iBYD's own device-class table
  (`android.hardware.bydauto.charging.BYDAutoChargingDevice`), so no probe is needed for it.
- **`lights.unlockEffect` was deferred** to Tier 2: its read-back (`LIGHTS_UNLOCK_WELCOME_EFFECT` 984612877)
  looks like an effect *choice*, not a switch, and the size of the effect list is unknown, so a `on`/`off`
  entry would misname it.

## Tier 2 — wave 2 (documented, not implemented)

| # | what | car feature | notes |
| -: | --- | --- | --- |
| 1 | Seat position adjust | `SETTING_DRIVER_SEAT_HORIZONTAL_ADJUST_SET` 850501648 and siblings | Gated on a parked/speed-zero `requires` state first — moving a seat by voice needs that interlock. |
| 2 | Rear-seat massage modes | `SET_REAR_LEFT/RIGHT_SEAT_MASSAGE_MODE_SET` 750780448 / 750780456 | Only if the car answers; trim dependent (rear massage is unfitted on this car). |
| 3 | Instrument theme + driving-info display | `INSTRUMENT_THEME_DISPLAY_SETTINGS_SET` 1324691474 → `INSTRUMENT_THEME_STATUS` 683679777; `SETTING_INSTRUMENT_DRIVING_INFORMATION_SET` 1276149794 | Pairs with the WolfOS cluster work. |
| 4 | Ambient custom modes / welcome ceremony | `LIGHT_ATMOSPHERE_CUSTOM_MODE_SET` 1276194861; `LIGHT_ATMOSPHERE_WELCOME_CLEMONY_SWITCH_SET` 1276153917 | Needs the mode list probed. |
| 5 | Unlock welcome light effect | `LIGHTS_UNLOCK_WELCOME_EFFECT_SET` 1324634142 → 984612877 | Needs the car's effect list before it can be named honestly. |
| 6 | Mirror vertical adjust | `SETTING_INTELL_VOICE_CONTROL_LO/RO_MIRROR_VER_PERCENTAGE_SET` | Percent move, reversible, read-back on the mirror state. |
| 7 | Third-row seat heat/vent | `SETTING_3RD_ROW_*` | Only if this car reports a third row. |

## Tier 3 — later (needs encoding probing or an explicit sign-off)

1. **PHEV energy**: charge schedule (`CHARGING_SCHEDULE_*`), charge-limit SOC (`924850200` / `924850194`),
   wireless charger switch `1312817218`, V2L discharge `734003214` / `734003232`, battery preheat.
2. **Off-road**: front diff lock (`SETTING_FRONT_DIFFERENTIAL_LOCK_REQUEST_SET` 1276260368 → 512753696), lift
   mode (`SETTING_LIFT_MODE_SWITCH_SIGNAL_SET` 850485279) — safety review and a parked interlock first.
3. **Airbag roll suppression in sand mode** (`RESCUE_AIRBAG_ROLL_SUPPRESSION_STATUS_SET` 1324564518) — queued
   with its test plan in `airbag-roll-suppression-finding.md`.
4. **`ac.fastDefog`** (`AC_FAST_HAZE_REMOVE_FUNCTION_SET` 1337982996) — no read-back in the table; probe first.
5. **`lights.findCar`** (`LIGHTS_FIND_CAR_WELCOME_SWITCH_SET` 1324634174 → 984612930) — the natural moment is
   outside the car, out of the cabin microphone's reach; only worth adding alongside a phone-side path.

## Out of scope — never (or until policy changes)

Door lock/unlock and all `DOOR_LOCK_*`, child-lock variants, sentry mode, valet mode, parking-radar control, all
ADAS/radar features, remote-control/face/NFC unlock, drone features, DTC/test/OTA/version/statistic groups, and
every engine/gearbox/motor/power/security setter. The registry will not even load an entry in a blocked domain
(`VehicleDomain`), and the dispatcher refuses one at send time (`VehicleSafety`).

## The on-car pass (when the testing hold lifts)

Per command: dispatch each value through `VehicleShellHelper --serve`, read the paired state with `BydAutoProbe
watch`, and record the value the car actually takes. Fix the JSON where the car disagrees (sunroof-style), ship
the corrections in the next beta, and replace the row's status here with **verified on car** — removing the id
from `UNVERIFIED` in `tools/gen_command_docs.py` so the generated table stops calling it a guess.
