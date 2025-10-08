package zr;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.s7;

/* loaded from: classes.dex */
public class d implements rg0.i2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f447029d;

    public d() {
        ArrayList arrayList = new ArrayList();
        this.f447029d = arrayList;
        arrayList.add(new h21.l0(new h21.m0()));
        arrayList.add(new com.tencent.mm.plugin.appbrand.appusage.r3());
        arrayList.add(new com.tencent.mm.plugin.appbrand.appusage.p());
        arrayList.add(new com.tencent.mm.plugin.appbrand.jsruntime.s1());
        arrayList.add(new com.tencent.mm.plugin.appbrand.menu.h0());
    }

    @Override // rg0.i2
    public void Cf(int i16) {
        Iterator it = ((ArrayList) this.f447029d).iterator();
        while (it.hasNext()) {
            s7 s7Var = (s7) it.next();
            if (s7Var.b(i16)) {
                System.currentTimeMillis();
                s7Var.c(i16);
                System.currentTimeMillis();
                s7Var.a();
            }
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }
}
