package y74;

import android.app.NotificationManager;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes9.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c f432787d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(0);
        this.f432787d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f432787d.f432789a.getSystemService("notification");
        o.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return (NotificationManager) systemService;
    }
}
