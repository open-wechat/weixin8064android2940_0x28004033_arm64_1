package y85;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import bv4.n0;
import com.tencent.mm.plugin.voipmp.platform.f0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.voipmp.v2.network.VoIPMPNetWorkController$connectivityReceiver$1;
import de4.b0;
import hv4.k;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import java.util.Objects;
import kotlin.jvm.internal.o;
import rg0.j1;
import wk5.i0;
import y85.h;
import z75.u;

/* loaded from: classes13.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public Network f432927a;

    /* renamed from: b, reason: collision with root package name */
    public ConnectivityManager.NetworkCallback f432928b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f432929c = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public final f f432930d;

    /* renamed from: e, reason: collision with root package name */
    public final VoIPMPNetWorkController$connectivityReceiver$1 f432931e;

    /* renamed from: f, reason: collision with root package name */
    public final e f432932f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f432933g;

    /* renamed from: h, reason: collision with root package name */
    public int f432934h;

    /* JADX WARN: Type inference failed for: r0v6, types: [com.tencent.mm.voipmp.v2.network.VoIPMPNetWorkController$connectivityReceiver$1] */
    public h() {
        ha0.e eVar = (ha0.e) n0.c(ha0.e.class);
        b bVar = new b(this);
        ((k) eVar).getClass();
        k.f265361p = bVar;
        this.f432930d = new f(this);
        this.f432931e = new BroadcastReceiver() { // from class: com.tencent.mm.voipmp.v2.network.VoIPMPNetWorkController$connectivityReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                o.g(context, "context");
                o.g(intent, "intent");
                if (o.b(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
                    h.b(this.f200430a);
                }
            }
        };
        this.f432932f = new e(this);
        this.f432934h = -1;
    }

    public static final void b(h hVar) {
        hVar.getClass();
        u uVar = u.f442664a;
        int iF = uVar.f();
        if (iF == hVar.f432934h) {
            return;
        }
        hVar.f432934h = iF;
        m2.j("MicroMsg.VoIPMPNetWorkController", "onNetworkChange: " + iF, null);
        f0.f167272b.s(b0.a(iF), i0.k(uVar.e()), c.f432922a);
    }

    public final void a() {
        m2.j("MicroMsg.VoIPMPNetWorkController", "try to UnregisterCellularNetwork", null);
        if (eo.h.c(21)) {
            Object systemService = a3.f181960a.getSystemService("connectivity");
            o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            if (this.f432928b != null) {
                StringBuilder sb6 = new StringBuilder("unregister networkcallback hashCode: ");
                ConnectivityManager.NetworkCallback networkCallback = this.f432928b;
                sb6.append(networkCallback != null ? networkCallback.hashCode() : 0);
                m2.j("MicroMsg.VoIPMPNetWorkController", sb6.toString(), null);
                try {
                    ConnectivityManager.NetworkCallback networkCallback2 = this.f432928b;
                    o.d(networkCallback2);
                    connectivityManager.unregisterNetworkCallback(networkCallback2);
                } catch (Exception unused) {
                    m2.j("MicroMsg.VoIPMPNetWorkController", "unregisterNetworkCallback Error", null);
                }
                this.f432928b = null;
                this.f432927a = null;
            }
        }
    }

    public final void c(int i16, boolean z16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IOException, IllegalArgumentException {
        m2.j("MicroMsg.VoIPMPNetWorkController", "start bindSocket " + i16 + " ToNetwork " + this.f432927a + " rebind " + z16, null);
        if (i16 == -1) {
            a();
        }
        if (!z16) {
            this.f432929c.add(Integer.valueOf(i16));
        }
        if (this.f432927a == null || !eo.h.c(23)) {
            return;
        }
        FileDescriptor fileDescriptor = new FileDescriptor();
        try {
            Field declaredField = FileDescriptor.class.getDeclaredField("descriptor");
            declaredField.setAccessible(true);
            declaredField.setInt(fileDescriptor, i16);
            Network network = this.f432927a;
            if (network != null) {
                network.bindSocket(fileDescriptor);
            }
            Objects.toString(this.f432927a);
        } catch (Exception unused) {
            m2.j("MicroMsg.VoIPMPNetWorkController", "bindSocketToNetwork Error", null);
        }
    }

    public final void d() {
        try {
            m2.j("MicroMsg.VoIPMPNetWorkController", "registerNetworkReceiver", null);
            j1.n().a(this.f432930d);
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            boolean zA = eo.h.a(33);
            VoIPMPNetWorkController$connectivityReceiver$1 voIPMPNetWorkController$connectivityReceiver$1 = this.f432931e;
            if (zA) {
                a3.f181960a.registerReceiver(voIPMPNetWorkController$connectivityReceiver$1, intentFilter);
            } else {
                a3.f181960a.registerReceiver(voIPMPNetWorkController$connectivityReceiver$1, intentFilter, 2);
            }
            e();
            this.f432933g = true;
        } catch (Exception e16) {
            m2.s("MicroMsg.VoIPMPNetWorkController", "registerNetworkReceiver err: " + e16.getMessage(), null);
        }
        m2.j("MicroMsg.VoIPMPNetWorkController", "In networkRequestViaCellular", null);
        if (eo.h.c(21)) {
            Object systemService = a3.f181960a.getSystemService("connectivity");
            o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addTransportType(0);
            builder.addCapability(12);
            NetworkRequest networkRequestBuild = builder.build();
            m2.j("MicroMsg.VoIPMPNetWorkController", "NetworkRequest toString: " + networkRequestBuild + " hashCode: " + networkRequestBuild.hashCode(), null);
            try {
                connectivityManager.requestNetwork(networkRequestBuild, new d(this));
            } catch (Exception unused) {
                m2.j("MicroMsg.VoIPMPNetWorkController", "missing the appropriate permissions", null);
            }
        }
        this.f432934h = u.f442664a.f();
    }

    public final void e() {
        if (eo.h.c(21)) {
            Object systemService = a3.f181960a.getSystemService("connectivity");
            o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().build();
            m2.j("MicroMsg.VoIPMPNetWorkController", "NetworkRequest toString: " + networkRequestBuild + " hashCode: " + networkRequestBuild.hashCode(), null);
            try {
                connectivityManager.registerNetworkCallback(networkRequestBuild, this.f432932f);
            } catch (Exception unused) {
                m2.j("MicroMsg.VoIPMPNetWorkController", "missing the appropriate permissions", null);
            }
        }
    }

    public final void f() {
        try {
            if (this.f432933g) {
                m2.j("MicroMsg.VoIPMPNetWorkController", "unregisterNetworkReceiver", null);
                j1.n().d(this.f432930d);
                a3.f181960a.unregisterReceiver(this.f432931e);
                if (eo.h.c(21)) {
                    Object systemService = a3.f181960a.getSystemService("connectivity");
                    o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                    ((ConnectivityManager) systemService).unregisterNetworkCallback(this.f432932f);
                }
                this.f432933g = false;
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.VoIPMPNetWorkController", "unregisterNetworkReceiver err: " + e16.getMessage(), null);
        }
        a();
        this.f432934h = -1;
    }
}
