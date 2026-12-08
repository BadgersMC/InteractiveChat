import com.loohp.interactivechat.utils.MCVersion;

public final class ModernVersionProof {
    private static void check(boolean result, String description) {
        if (!result) throw new AssertionError(description);
    }
    public static void main(String[] args) {
        check(MCVersion.MINIMUM_SUPPORTED_VERSION == MCVersion.V26_2, "minimum");
        check(MCVersion.fromVersion("git-Leaf (MC: 26.2)") == MCVersion.V26_2, "26.2");
        check(MCVersion.fromVersion("git-Leaf (MC: 26.3)") == MCVersion.V26_3, "26.3");
        check(MCVersion.fromVersion("git-Paper (MC: 26.1.2)") == MCVersion.UNSUPPORTED, "old version");
        check(MCVersion.fromVersion("git-Paper (MC: 1.21.11)") == MCVersion.UNSUPPORTED, "legacy version");
        check(MCVersion.fromVersion("git-Paper (MC: 26.4)") == MCVersion.UNSUPPORTED, "unimplemented future version");
        check(MCVersion.fromNumber(41) == MCVersion.V26_2, "stable protocol version 41");
        check(MCVersion.fromNumber(42) == MCVersion.V26_3, "stable protocol version 42");
        check(MCVersion.fromNumber(40) == MCVersion.UNSUPPORTED, "old protocol version");
        check(MCVersion.fromPackageName("org.bukkit.craftbukkit.v1_21_R7") == MCVersion.UNSUPPORTED, "legacy package");
        System.out.println("10 modern-version checks passed.");
    }
}
