package z14;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import e24.j;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.g0;
import v14.k0;
import v14.v;
import v14.w;
import wq4.d26;
import wq4.k16;
import wq4.l26;
import wq4.x16;
import x14.l;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a */
    public final j f441065a;

    /* renamed from: b */
    public final g f441066b;

    /* renamed from: c */
    public final String f441067c;

    /* renamed from: d */
    public final long f441068d;

    /* renamed from: e */
    public final h f441069e;

    /* renamed from: f */
    public final a f441070f;

    /* renamed from: g */
    public String f441071g;

    public f(j story, l26 storyTImeline, g storyItemScene) {
        LinkedList linkedList;
        LinkedList linkedList2;
        LinkedList linkedList3;
        LinkedList linkedList4;
        boolean z16;
        e24.b bVar;
        int i16;
        String str;
        int i17;
        int i18;
        o.g(story, "story");
        o.g(storyTImeline, "storyTImeline");
        o.g(storyItemScene, "storyItemScene");
        this.f441065a = story;
        this.f441066b = storyItemScene;
        this.f441067c = "MicroMsg.StoryGalleryItem";
        long j16 = story.field_storyID;
        this.f441068d = j16;
        int i19 = (int) story.systemRowid;
        int i26 = story.field_createTime;
        String str2 = story.field_userName;
        String str3 = "";
        h hVar = new h(i19, j16, i26, str2 == null ? "" : str2);
        if (storyTImeline.f403696h.f406187e.size() > 0) {
            Object obj = storyTImeline.f403696h.f406187e.get(0);
            o.f(obj, "get(...)");
            hVar.f441080f = (x16) obj;
        }
        this.f441069e = hVar;
        this.f441070f = new a();
        d26 d26Var = new d26();
        try {
            d26Var.parseFrom(story.field_attrBuf);
        } catch (Exception unused) {
        }
        String strE = story.field_userName;
        strE = strE == null ? w.f377876t.e() : strE;
        a aVar = this.f441070f;
        aVar.getClass();
        aVar.f441055a = strE;
        aVar.f441056b = story.field_storyID;
        aVar.f441057c = 0;
        story.F0();
        e24.b bVarG0 = w.f377876t.f().G0(story.field_storyID);
        boolean z17 = bVarG0 == null || bVarG0.field_readCommentTime == 0;
        Iterator it = d26Var.f396994n.iterator();
        boolean z18 = false;
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedList = aVar.f441062h;
            linkedList2 = aVar.f441061g;
            if (!zHasNext) {
                break;
            }
            k16 k16Var = (k16) it.next();
            o.d(k16Var);
            x14.a aVar2 = new x14.a(k16Var);
            if (bVarG0 != null && (i18 = bVarG0.field_readCommentTime) > 0 && aVar2.f419399c > i18) {
                if (!x8.D0(aVar2.f419397a, w.f377876t.e())) {
                    aVar2.f419402f = true;
                    z18 = true;
                }
            }
            linkedList2.add(aVar2);
            linkedList.add(aVar2);
            String str4 = aVar.f441055a;
            o.g(str4, "<set-?>");
            aVar2.f419407k = str4;
            story.I0();
        }
        Iterator it5 = d26Var.f396996p.iterator();
        boolean z19 = false;
        while (true) {
            boolean zHasNext2 = it5.hasNext();
            linkedList3 = aVar.f441063i;
            if (!zHasNext2) {
                break;
            }
            k16 k16Var2 = (k16) it5.next();
            Iterator it6 = it5;
            o.d(k16Var2);
            x14.a aVar3 = new x14.a(k16Var2);
            if (bVarG0 == null || (i17 = bVarG0.field_readCommentTime) <= 0) {
                str = str3;
            } else {
                str = str3;
                if (aVar3.f419399c > i17) {
                    if (!x8.D0(aVar3.f419397a, w.f377876t.e())) {
                        aVar3.f419402f = true;
                        z19 = true;
                    }
                }
            }
            linkedList2.add(aVar3);
            linkedList3.add(aVar3);
            String str5 = aVar.f441055a;
            o.g(str5, "<set-?>");
            aVar3.f419407k = str5;
            story.I0();
            it5 = it6;
            str3 = str;
        }
        String str6 = str3;
        Iterator it7 = d26Var.f397006z.iterator();
        boolean z26 = false;
        while (true) {
            boolean zHasNext3 = it7.hasNext();
            linkedList4 = aVar.f441064j;
            if (!zHasNext3) {
                break;
            }
            k16 k16Var3 = (k16) it7.next();
            Iterator it8 = it7;
            o.d(k16Var3);
            x14.a aVar4 = new x14.a(k16Var3);
            if (bVarG0 == null || (i16 = bVarG0.field_readCommentTime) <= 0) {
                bVar = bVarG0;
            } else {
                bVar = bVarG0;
                if (aVar4.f419399c > i16) {
                    if (!x8.D0(aVar4.f419397a, w.f377876t.e())) {
                        aVar4.f419402f = true;
                        z26 = true;
                    }
                }
            }
            linkedList4.add(aVar4);
            String str7 = aVar.f441055a;
            o.g(str7, "<set-?>");
            aVar4.f419407k = str7;
            story.I0();
            it7 = it8;
            bVarG0 = bVar;
        }
        if (linkedList2.size() > 1) {
            g0.t(linkedList2, new b());
        }
        if (linkedList.size() > 1) {
            g0.t(linkedList, new c());
        }
        if (linkedList3.size() > 1) {
            g0.t(linkedList3, new d());
        }
        if (linkedList4.size() > 1) {
            g0.t(linkedList4, new e());
        }
        if (!z17 || linkedList2.size() <= 0) {
            z16 = false;
        } else {
            l lVar = l.f419421d;
            Object obj2 = linkedList2.get(0);
            o.f(obj2, "get(...)");
            x14.a aVar5 = (x14.a) obj2;
            v vVar = w.f377876t;
            e24.a aVarF = vVar.f();
            long j17 = this.f441068d;
            e24.b bVarG02 = aVarF.G0(j17);
            if (bVarG02 == null) {
                bVarG02 = new e24.b();
                bVarG02.field_storyId = j17;
            }
            bVarG02.field_readCommentId = aVar5.f419401e;
            bVarG02.field_readCommentTime = aVar5.f419399c;
            z16 = false;
            vVar.f().update(bVarG02, new String[0]);
        }
        aVar.f441058d = (z19 || z18) ? true : z16;
        aVar.f441059e = z26;
        aVar.f441060f = z18;
        String str8 = story.field_userName;
        this.f441071g = str8;
        k0 k0Var = k0.f377867a;
        h hVar2 = this.f441069e;
        if (!((w6.k(k0Var.c(hVar2.f441080f, str8 == null ? str6 : str8)) || w6.k(k0Var.d(hVar2.f441080f))) ? true : z16)) {
            String str9 = hVar2.f441080f.A;
            if (!((str9 == null || str9.length() == 0) ? true : z16)) {
                return;
            }
        }
        m2.j(this.f441067c, "LogStory: " + this, null);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        f fVar = (f) obj;
        return this.f441068d == fVar.f441068d && o.b(this.f441069e, fVar.f441069e) && o.b(this.f441070f, fVar.f441070f) && this.f441065a.E0().f414840e == fVar.f441065a.E0().f414840e;
    }

    public String toString() {
        return "StoryGalleryItem(videoItem=" + this.f441069e + ", comment=" + this.f441070f + ')';
    }

    public /* synthetic */ f(j jVar, l26 l26Var, g gVar, int i16, kotlin.jvm.internal.i iVar) {
        this(jVar, l26Var, (i16 & 4) != 0 ? g.f441072d : gVar);
    }
}
