package com.example.datatile;

import android.app.usage.NetworkStatsManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import android.text.format.Formatter;

import java.util.Calendar;

public class DataTileService extends TileService {

    @Override
    public void onStartListening() {
        refresh();
    }

    @Override
    public void onTileAdded() {
        refresh();
    }

    @Override
    public void onClick() {
        refresh();
    }

    private void refresh() {
        Tile tile = getQsTile();
        if (tile == null) return;

        long mobile = usage(ConnectivityManager.TYPE_MOBILE);
        long wifi = usage(ConnectivityManager.TYPE_WIFI);

        if (mobile < 0 || wifi < 0) {
            tile.setLabel("Data Tile");
            tile.setSubtitle("Open app, grant access");
            tile.setState(Tile.STATE_INACTIVE);
        } else {
            tile.setLabel("Mobile: " + Formatter.formatShortFileSize(this, mobile));
            tile.setSubtitle("Wi-Fi\u2002\u2009: " + Formatter.formatShortFileSize(this, wifi));
            tile.setState(Tile.STATE_ACTIVE);
        }
        tile.updateTile();
    }

    private long startOfToday() {
        Calendar c = Calendar.getInstance();
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        c.set(Calendar.MILLISECOND, 0);
        return c.getTimeInMillis();
    }

    private long usage(int type) {
        try {
            NetworkStatsManager nsm =
                    (NetworkStatsManager) getSystemService(Context.NETWORK_STATS_SERVICE);
            android.app.usage.NetworkStats.Bucket b = nsm.querySummaryForDevice(
                    type, null, startOfToday(), System.currentTimeMillis());
            return b.getRxBytes() + b.getTxBytes();
        } catch (Exception e) {
            return -1;
        }
    }
}
