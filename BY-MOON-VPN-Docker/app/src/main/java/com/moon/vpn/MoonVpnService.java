package com.moon.vpn;

import android.net.VpnService;

/**
 * Reserved VPN service entry point.
 * A production tunnel must attach a real packet engine to the TUN file
 * descriptor before reporting a connected state. This starter intentionally
 * does not establish a fake connection.
 */
public class MoonVpnService extends VpnService {
}
