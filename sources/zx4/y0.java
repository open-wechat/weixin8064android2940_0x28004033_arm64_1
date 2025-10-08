package zx4;

import android.os.Bundle;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.pluginsdk.ui.tools.i6;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y0 {

    /* renamed from: b, reason: collision with root package name */
    public ImageQBarDataBean f448152b;

    /* renamed from: c, reason: collision with root package name */
    public ImageQBarDataBean f448153c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f448154d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f448155e;

    /* renamed from: i, reason: collision with root package name */
    public int f448159i;

    /* renamed from: j, reason: collision with root package name */
    public Bundle f448160j;

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f448151a = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public int f448156f = -1;

    /* renamed from: g, reason: collision with root package name */
    public final int f448157g = -1;

    /* renamed from: h, reason: collision with root package name */
    public String f448158h = "";

    /* renamed from: k, reason: collision with root package name */
    public String f448161k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f448162l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f448163m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f448164n = "";

    public final void a(RecogQBarOfImageFileResultEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        this.f448151a.clear();
        this.f448152b = null;
        this.f448153c = null;
        this.f448151a = i6.f181266a.a(event);
    }
}
