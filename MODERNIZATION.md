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

## XSeries source build investigation

Both draft PR heads matched the supplied baselines for the modernization work.
Nine Maven model checks passed again on the two clean worktrees.

LOOHP/XSeries PR #1 head d9f4a39bf9793e18cf89895719bb35df3ca03455
contains the 26.3 materials, tags and entity types. The source POM identifies
itself as 13.7.1. InteractiveChat commit 55528e1b selected 13.7.1-Fork-26.3
two days after the candidate head. This establishes a candidate source mapping
but does not establish identity with the published artifact.

The unmodified candidate reactor failed at commons because CodeMC did not
resolve full Spigot 26.2-R0.1-20260616.165333-1. A local build experiment
uses Spigot API and explicit provided Authlib dependencies with a Java 25
Surefire toolchain. The candidate is isolated at
D:/BadgersMC-Dev/XSeries-InteractiveChat-source-20261207 and uses the
distinct revision 13.7.1-Enthusia-d9f4a39. Build logs are kept in that clone.

The API-only compile reached all six Maven modules and compiled the core test
sources. Surefire then ran DummyBasicServer.test, which requires a real
CraftBukkit server and failed with ClassNotFoundException for
org.bukkit.craftbukkit.Main. The candidate artifact was not installed.
The core POM exposes xseries.version for explicit source-build testing and
keeps the released coordinate as its default. Next, provision a real server
for the XSeries fixture and run the full reactor before changing the CI pin.
