package zh4;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.WCTopicSessionInputStruct;
import mh4.e3;

/* loaded from: classes15.dex */
public abstract class b {
    public static void a(View view, int i16, String str, String str2, int i17, String str3, String str4, int i18, long j16) {
        WCTopicSessionInputStruct wCTopicSessionInputStruct = new WCTopicSessionInputStruct();
        wCTopicSessionInputStruct.f59260d = i16;
        wCTopicSessionInputStruct.f59261e = wCTopicSessionInputStruct.b("EnterSceneId", str, true);
        wCTopicSessionInputStruct.f59262f = wCTopicSessionInputStruct.b("RequestId", str2, true);
        wCTopicSessionInputStruct.f59263g = i17;
        wCTopicSessionInputStruct.f59264h = wCTopicSessionInputStruct.b("QueryKey", str3, true);
        wCTopicSessionInputStruct.f59265i = wCTopicSessionInputStruct.b("SessionId", str4, true);
        wCTopicSessionInputStruct.f59266j = i18;
        wCTopicSessionInputStruct.f59267k = j16;
        wCTopicSessionInputStruct.k();
        e3.m(wCTopicSessionInputStruct);
    }
}
