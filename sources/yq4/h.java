package yq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class h extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f438749d;

    /* renamed from: e, reason: collision with root package name */
    public String f438750e;

    /* renamed from: f, reason: collision with root package name */
    public String f438751f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f438752g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h)) {
            return false;
        }
        h hVar = (h) fVar;
        return oy0.f.a(this.f438749d, hVar.f438749d) && oy0.f.a(this.f438750e, hVar.f438750e) && oy0.f.a(this.f438751f, hVar.f438751f) && oy0.f.a(this.f438752g, hVar.f438752g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f438752g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f438749d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f438750e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f438751f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.g(4, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f438749d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f438750e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f438751f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.g(4, 1, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        h hVar = (h) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hVar.f438749d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            hVar.f438750e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            hVar.f438751f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        hVar.f438752g.add(aVar3.k(iIntValue));
        return 0;
    }
}
