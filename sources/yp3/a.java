package yp3;

import java.util.List;

/* loaded from: classes3.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f438343d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f438344e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f438345f;

    public a(di5.p pVar, int i16, List list) {
        this.f438343d = pVar;
        this.f438344e = i16;
        this.f438345f = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f438343d.invoke(Integer.valueOf(this.f438344e + 1), Integer.valueOf(this.f438345f.size()));
    }
}
