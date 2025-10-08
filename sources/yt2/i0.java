package yt2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class i0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f439430d;

    /* renamed from: e */
    public String f439431e;

    /* renamed from: g */
    public int f439433g;

    /* renamed from: f */
    public final LinkedList f439432f = new LinkedList();

    /* renamed from: h */
    public final LinkedList f439434h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) fVar;
        return oy0.f.a(Integer.valueOf(this.f439430d), Integer.valueOf(i0Var.f439430d)) && oy0.f.a(this.f439431e, i0Var.f439431e) && oy0.f.a(this.f439432f, i0Var.f439432f) && oy0.f.a(Integer.valueOf(this.f439433g), Integer.valueOf(i0Var.f439433g)) && oy0.f.a(this.f439434h, i0Var.f439434h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f439434h;
        LinkedList linkedList2 = this.f439432f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f439430d);
            String str = this.f439431e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, linkedList2);
            aVar.e(4, this.f439433g);
            aVar.g(5, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f439430d) + 0;
            String str2 = this.f439431e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.g(3, 1, linkedList2) + gl5.a.e(4, this.f439433g) + gl5.a.g(5, 1, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        i0 i0Var = (i0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            i0Var.f439430d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            i0Var.f439431e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            i0Var.f439432f.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 4) {
            i0Var.f439433g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        i0Var.f439434h.add(aVar3.k(iIntValue));
        return 0;
    }
}
