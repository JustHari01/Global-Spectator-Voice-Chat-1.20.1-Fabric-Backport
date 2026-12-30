import io.daxcess.spectatorchat.data.GroupMode;
import java.util.UUID;

public class RoutingTest {
    public static void main(String[] args) {
        UUID a = new UUID(0, 1), b = new UUID(0, 2);
        UUID[] groups = {null, a, b};
        int n = 0;
        for (GroupMode mode : GroupMode.values()) {
            for (boolean spectator : new boolean[]{false,true}) {
                String expected = switch (mode) {
                    case GROUP_ONLY -> spectator ? "100010001" : "000000000";
                    case GROUP_PLUS_SPECTATORS -> spectator ? "111111111" : "000010001";
                    case SPECTATOR_ONLY -> spectator ? "111111111" : "000000000";
                };
                int i=0;
                for (UUID from : groups) for (UUID to : groups) {
                    if (mode.accepts(spectator,from,to) != (expected.charAt(i++)=='1'))
                        throw new AssertionError(mode+" "+spectator+" "+from+" "+to);
                    n++;
                }
            }
        }
        System.out.println("Routing cases passed: "+n);
    }
}
