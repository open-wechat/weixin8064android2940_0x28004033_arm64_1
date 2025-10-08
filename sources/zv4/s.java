package zv4;

import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class s implements y20.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f447745a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wv4.i f447746b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f447747c;

    public s(t tVar, HashMap map, wv4.i iVar) {
        this.f447747c = tVar;
        this.f447745a = map;
        this.f447746b = iVar;
    }

    @Override // y20.j
    public void a(List list, Map map, Map map2, List list2, Map map3, y20.k kVar, int i16, long j16) {
    }

    @Override // y20.j
    public Map b() {
        return null;
    }

    @Override // y20.j
    public void c(String str, List list, int i16, y20.k kVar, int i17, long j16) {
    }

    @Override // y20.j
    public void d(String str, List list, int i16, y20.k kVar, int i17, long j16, String str2) throws ClassNotFoundException, IOException {
        t.a(this.f447747c, str, list, kVar.ordinal(), i17, j16, str2, UDRConstants$UDRResourceScene.SpecifiedCheck, this.f447745a, this.f447746b);
        t.b(this.f447747c, str, i16);
    }

    @Override // y20.j
    public void e(List list, Map map, List list2, Map map2, y20.k kVar, int i16, long j16, int i17, int i18, com.tencent.mm.protobuf.g gVar) {
    }
}
