package z7;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;

/* loaded from: classes14.dex */
public class j implements b {

    /* renamed from: f, reason: collision with root package name */
    public static final IntentFilter f442255f = new IntentFilter("android.intent.action.CONFIGURATION_CHANGED");

    /* renamed from: a, reason: collision with root package name */
    public final k f442256a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f442257b;

    /* renamed from: c, reason: collision with root package name */
    public final a f442258c;

    /* renamed from: d, reason: collision with root package name */
    public BroadcastReceiver f442259d;

    /* renamed from: e, reason: collision with root package name */
    public h f442260e = null;

    public j(k kVar, Context context, a aVar) {
        this.f442256a = kVar;
        this.f442257b = context;
        this.f442258c = aVar;
    }

    @Override // z7.b
    public void a() {
        if (this.f442259d != null) {
            return;
        }
        i iVar = new i(this);
        this.f442259d = iVar;
        this.f442257b.registerReceiver(iVar, f442255f);
        h hVarA = this.f442256a.a();
        this.f442260e = hVarA;
        this.f442258c.a(hVarA);
    }

    @Override // z7.b
    public void b() {
        BroadcastReceiver broadcastReceiver = this.f442259d;
        if (broadcastReceiver == null) {
            return;
        }
        this.f442257b.unregisterReceiver(broadcastReceiver);
        this.f442259d = null;
    }
}
