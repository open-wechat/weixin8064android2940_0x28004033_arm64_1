package zh0;

import android.view.View;

/* loaded from: classes3.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f444765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f444766e;

    public a(b bVar, View view) {
        this.f444765d = bVar;
        this.f444766e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f444766e;
        this.f444765d.c(view.getWidth(), view.getHeight());
    }
}
