# Enthusia modern server target

Draft, not a deployable release. Based on FainNeito/InteractiveChat
9db3ac2cd120d68640fcd1d7eb368e5a6b559e01; retains the upstream sender sanitization
fix and the network shulker/tooltip compatibility sources.

The active reactor is parent, abstraction, V26_2, V26_3, common. Historical
adapter source is retained for upstream synchronization, but not built or shaded.
Java 25; shared server dependencies target 26.2. Paper API uses the network's
26.2.build.129-stable baseline. NMS modules retain their respective real
CraftBukkit artifacts. Minecraft versions without a built adapter, including
future releases, fail closed. Proxy features remain in scope.

The fork uses distinct numeric version 2026.1.3.0.1, compatible with the existing
numeric version parser. The matching addon must compile against this provider.

Evidence (Windows, 2026-12-07): four static Maven-model tests and ten real
MCVersion checks (javac against the resolved Spigot 26.2 API) passed. Maven
3.9.9/JDK25 compiled the abstraction and both modern adapters, reached common;
the full build was not certified. Loohp repository still returned HTTP 521.
Hosted clean build, dependency provenance and runtime checks on Leaf/Paper
26.2 and 26.3 are required before updating network gitlinks.

The existing proxy integrations and shared legacy enum constants are preserved.
Review version/protocol compatibility, configuration migration, tooltip and
shulker behavior, moderation, and all applicable tests before release.
