package yy0;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class h1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f440424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tl.a f440425e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f440426f;

    public h1(Context context, tl.a aVar, int i16) {
        this.f440424d = context;
        this.f440425e = aVar;
        this.f440426f = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        c01.b.c(this.f440424d, this.f440425e.f365351a, this.f440426f, false);
    }
}
