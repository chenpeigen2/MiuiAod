package com.android.systemui.plugins;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

public interface DozeServicePlugin {
    int getVersion();

    void onCreate(Context sysuiContext, Context pluginContext);

    void onDestroy();

    void onDreamingStarted(ViewGroup root);

    void onDreamingStopped();

    Map onRequestFocusView(int bits, View view, Bundle bundle);

    Map onSystemUIAction(int action, Bundle bundle);

    void setDozeRequester(RequestDoze requester);

    interface RequestDoze {
        void onDozingRequested(boolean dozing);

        Bundle onAodRequest(int request, Bundle bundle);

        void onRequestClockHide();

        void onRequestHideDoze();

        void onRequestShowDoze();
    }
}
