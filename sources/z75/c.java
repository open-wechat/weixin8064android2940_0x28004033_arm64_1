package z75;

import com.tencent.mm.autogen.events.VoipCheckIsDeviceUsingEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import di5.a;
import dl.v00;
import kotlin.jvm.internal.o;
import z75.c;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a */
    public static final c f442578a = new c();

    /* renamed from: b */
    public static boolean f442579b;

    /* renamed from: c */
    public static di5.a f442580c;

    /* renamed from: d */
    public static final IListener f442581d;

    /* renamed from: e */
    public static boolean f442582e;

    /* renamed from: f */
    public static String f442583f;

    static {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f442581d = new IListener<VoipCheckIsDeviceUsingEvent>(b0Var) { // from class: com.tencent.mm.voipmp.helper.DeviceOccupyHelper$mCheckDeviceLsn$1
            {
                this.__eventId = 1403859438;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipCheckIsDeviceUsingEvent event = (VoipCheckIsDeviceUsingEvent) iEvent;
                o.g(event, "event");
                boolean z16 = c.f442579b;
                v00 v00Var = event.f52284g;
                v00Var.f214311a = z16;
                a aVar = c.f442580c;
                v00Var.f214312b = aVar != null ? ((Boolean) aVar.invoke()).booleanValue() : false;
                v00Var.f214313c = true;
                v00Var.f214314d = c.f442583f;
                return false;
            }
        };
        f442583f = "";
    }

    public final void a(boolean z16, String talkerUsername, di5.a aVar) {
        kotlin.jvm.internal.o.g(talkerUsername, "talkerUsername");
        m2.j("MicroMsg.ILinkVoIPDeviceOccupyHelper", "alive() called with: videoMode = " + z16 + ", talkerUsername: " + talkerUsername, null);
        f442582e = true;
        f442580c = aVar;
        f442583f = talkerUsername;
        f442579b = z16;
        f442581d.alive();
        VoipEvent voipEvent = new VoipEvent();
        voipEvent.f52286g.f214525b = 7;
        voipEvent.e();
    }

    public final void b() {
        m2.j("MicroMsg.ILinkVoIPDeviceOccupyHelper", "dead: ", null);
        f442582e = false;
        f442581d.dead();
        f442580c = null;
        VoipEvent voipEvent = new VoipEvent();
        voipEvent.f52286g.f214525b = 11;
        voipEvent.e();
    }
}
