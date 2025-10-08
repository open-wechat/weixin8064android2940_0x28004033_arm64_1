package ya3;

import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a */
    public String f433453a;

    /* renamed from: b */
    public FinderObject f433454b;

    public b(String str, FinderObject finderObject, int i16, i iVar) {
        str = (i16 & 1) != 0 ? null : str;
        finderObject = (i16 & 2) != 0 ? null : finderObject;
        this.f433453a = str;
        this.f433454b = finderObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f433453a, bVar.f433453a) && o.b(this.f433454b, bVar.f433454b);
    }

    public int hashCode() {
        String str = this.f433453a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        FinderObject finderObject = this.f433454b;
        return iHashCode + (finderObject != null ? finderObject.hashCode() : 0);
    }

    public String toString() {
        return "FinderItem(thumbUrl=" + this.f433453a + ", finderObj=" + this.f433454b + ')';
    }
}
