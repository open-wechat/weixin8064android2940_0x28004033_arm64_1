package zv4;

import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class o implements y20.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f447735a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wv4.i f447736b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f447737c;

    public o(t tVar, HashMap map, wv4.i iVar) {
        this.f447737c = tVar;
        this.f447735a = map;
        this.f447736b = iVar;
    }

    @Override // y20.j
    public void a(List list, Map map, Map map2, List list2, Map map3, y20.k kVar, int i16, long j16) {
    }

    @Override // y20.j
    public Map b() {
        return null;
    }

    @Override // y20.j
    public void c(String str, List list, int i16, y20.k kVar, int i17, long j16) throws ClassNotFoundException, IOException {
        t.a(this.f447737c, str, list, kVar.ordinal(), i17, j16, null, UDRConstants$UDRResourceScene.Check, this.f447735a, this.f447736b);
        t.b(this.f447737c, str, i16);
    }

    @Override // y20.j
    public void d(String str, List list, int i16, y20.k kVar, int i17, long j16, String str2) {
    }

    @Override // y20.j
    public void e(List list, Map map, List list2, Map map2, y20.k kVar, int i16, long j16, int i17, int i18, com.tencent.mm.protobuf.g gVar) {
    }
}
