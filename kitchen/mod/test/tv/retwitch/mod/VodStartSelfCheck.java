package tv.retwitch.mod;

/** JVM self-check; run like RnFollowingSelfCheck with assertions enabled. */
public final class VodStartSelfCheck {
    public static void main(String[] args) {
        String current = "VideoFragment(broadcast=Broadcast(id=123), owner=Owner(channelModelFragment="
                + "ChannelModelFragment(__typename=User, stream=Stream(id=123, game=null))))";
        assert VodStart.sameBroadcast(123, current);
        assert !VodStart.sameBroadcast(124, current); // an old VOD while the owner is live
        assert !VodStart.sameBroadcast(0, current);
        assert !VodStart.sameBroadcast(123, "VideoFragment(broadcast=Broadcast(id=123), stream=null)");
        assert !VodStart.sameBroadcast(123, null);
        assert !VodStart.sameBroadcast(123, "Stream(id=1234, game=null)");
        assert VodStart.initialMillis(true, true, null, 0) == 1; // milliseconds, not one second
        assert VodStart.initialMillis(false, true, null, 0) == 0;
        assert VodStart.initialMillis(true, false, null, 0) == 0;
        assert VodStart.initialMillis(true, true, 0, 0) == 0; // even a saved zero is history
        assert VodStart.initialMillis(true, true, 30, 0) == 0;
        assert VodStart.initialMillis(true, true, -1, 0) == 0;
        assert VodStart.initialMillis(true, true, null, 120000) == 120000; // explicit link time
        assert VodStart.initialMillis(true, true, 45, 45000) == 45000; // local resume
        assert VodStart.initialMillis(true, true, null, -1) == -1; // unknown position
        System.out.println("VodStartSelfCheck OK");
    }
}
