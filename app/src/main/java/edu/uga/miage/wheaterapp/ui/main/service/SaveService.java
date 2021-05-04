package edu.uga.miage.wheaterapp.ui.main.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Profil;

public class SaveService extends Service {
    public SaveService() {
    }

    @Override
    public IBinder onBind(Intent intent) {
        // TODO: Return the communication channel to the service.
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        LogHelper.Info("ClearFromRecentService Service Started");
        return START_NOT_STICKY;
    }

    @Override
    public void onDestroy() {
        Profil.getInstance().save(getBaseContext());
        super.onDestroy();
        LogHelper.Info("ClearFromRecentService Service Destroyed");
    }

    @Override
    public void onTaskRemoved(Intent rootIntent) {
        LogHelper.Info("ClearFromRecentService END");
        stopSelf();
    }
}