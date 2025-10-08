package yv2;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.l f440029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f440030e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f440031f;

    public o(u uVar, oh5.l lVar, int i16) {
        this.f440031f = uVar;
        this.f440029d = lVar;
        this.f440030e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        oh5.l lVar = this.f440029d;
        boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
        u uVar = this.f440031f;
        if (!zBooleanValue) {
            uVar.a(uVar.f440042m);
            uVar.f440036d.setVisibility(8);
            return;
        }
        uVar.f440037e.setVisibility(8);
        uVar.f440041i.setBackgroundResource(R.color.a9e);
        uVar.f440036d.setVisibility(0);
        String str = (String) lVar.f319908e;
        uVar.f440036d.setRepeatCount(this.f440030e);
        uVar.f440036d.setPath(str);
        uVar.f440036d.setScaleMode(3);
        uVar.f440036d.g();
    }
}
