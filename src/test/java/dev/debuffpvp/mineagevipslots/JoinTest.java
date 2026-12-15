package dev.debuffpvp.mineagevipslots;

import java.lang.reflect.Proxy;
import org.bukkit.event.player.PlayerLoginEvent.Result;
import org.bukkit.permissions.Permissible;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

final class JoinTest {
    private static Permissible player(boolean op, boolean grant) {
        return (Permissible) Proxy.newProxyInstance(JoinTest.class.getClassLoader(),
                new Class<?>[]{Permissible.class}, (proxy, method, args) -> {
                    switch (method.getName()) {
                        case "isOp": return op;
                        case "hasPermission":
                            assertFalse(op, "operator should not depend on a permission provider");
                            assertEquals("mineagevipslots.join", args[0]);
                            return grant;
                        default: throw new AssertionError(method);
                    }
                });
    }

    @Test void leavesEveryOtherDecisionAloneWithoutConsultingPermissions() {
        for (Result result : Result.values()) {
            if (result != Result.KICK_FULL) {
                assertFalse(MineageVipSlotsPlugin.canAdmit(result, null), result.name());
            }
        }
    }

    @Test void grantsOnlyOpsAndPlayersWithTheNode() {
        assertFalse(MineageVipSlotsPlugin.canAdmit(Result.KICK_FULL, player(false, false)));
        assertTrue(MineageVipSlotsPlugin.canAdmit(Result.KICK_FULL, player(false, true)));
        assertTrue(MineageVipSlotsPlugin.canAdmit(Result.KICK_FULL, player(true, true)));
        assertTrue(MineageVipSlotsPlugin.canAdmit(Result.KICK_FULL, player(true, false)));
    }
}
