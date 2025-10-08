package y64;

import android.os.ParcelFileDescriptor;

/* loaded from: classes14.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f432490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ParcelFileDescriptor f432491e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(f0 f0Var, ParcelFileDescriptor parcelFileDescriptor) {
        super(0);
        this.f432490d = f0Var;
        this.f432491e = parcelFileDescriptor;
    }

    @Override // di5.a
    public Object invoke() {
        this.f432490d.f432406a.setDataSource(this.f432491e);
        return oh5.f0.f319900a;
    }
}
