package zo;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.autogen.events.FinderCommentChangeEvent;
import com.tencent.mm.autogen.events.FinderExposeInfoChangeEvent;
import com.tencent.mm.autogen.events.FinderPostRefFeedCommentEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.kd0;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dl.eb;
import dl.ka;
import dl.tc;
import dl.va;
import dz0.d2;
import dz0.pa;
import g32.i4;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import wq4.al2;
import wq4.e30;
import wq4.g30;
import wq4.hs6;
import wq4.kd;
import wq4.lt0;
import wq4.mt0;
import wq4.nh5;
import wq4.rq0;
import wq4.ud2;
import wq4.z20;

/* loaded from: classes2.dex */
public final class i extends d {

    /* renamed from: o */
    public final ld0 f446424o;

    /* renamed from: p */
    public final g30 f446425p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ld0 localObj, al2 al2Var, g30 g30Var, com.tencent.mm.protobuf.g gVar, int i16) {
        super(al2Var);
        kotlin.jvm.internal.o.g(localObj, "localObj");
        this.f446424o = localObj;
        this.f446425p = g30Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lt0 lt0Var = new lt0();
        lt0Var.set(1, localObj.e1());
        a20 a20Var = a20.f118939a;
        lt0Var.set(2, Long.valueOf(localObj.field_feedId));
        String str = localObj.field_objectNonceId;
        lt0Var.set(11, str == null ? "" : str);
        lt0Var.set(6, localObj.c1());
        lt0Var.set(3, localObj.j());
        lt0Var.set(5, Long.valueOf(localObj.Y0()));
        lt0Var.set(8, localObj.getClientId());
        lt0Var.set(10, Integer.valueOf(localObj.field_scene));
        lt0Var.set(9, Long.valueOf(localObj.d1()));
        lt0Var.set(7, 0);
        i4 i4Var = i4.f235504a;
        lt0Var.set(12, i4Var.b(3906, al2Var));
        pa paVar = (pa) bv4.n0.c(pa.class);
        long j16 = localObj.field_feedId;
        rq0 rq0Var = (rq0) lt0Var.getCustom(12);
        lt0Var.set(13, ((d2) paVar).Ba(j16, rq0Var != null ? rq0Var.getInteger(1) : 0));
        lt0Var.set(14, Integer.valueOf(localObj.field_actionInfo.getInteger(8) >= 10001 ? 0 : localObj.field_actionInfo.getInteger(8)));
        lt0Var.set(15, localObj.field_actionInfo.getList(9));
        lt0Var.set(20, localObj.field_actionInfo.getList(10));
        lt0Var.set(16, localObj.f119980p0);
        lt0Var.set(17, localObj.f119982x0);
        lt0Var.set(18, Integer.valueOf(localObj.F0()));
        lt0Var.set(19, localObj.E0());
        if (g30Var != null) {
            lt0Var.set(18, 4);
            z20 z20Var = new z20();
            z20Var.set(3, g30Var);
            lt0Var.set(19, z20Var);
            m2.j("FinderCommentCGI", "CgiReplyFinderComment init: ref feed id=" + ah0.v.t(g30Var.getLong(0)) + ", type=" + g30Var.getInteger(1), null);
        }
        m2.j("FinderCommentCGI", "commentPastedList = " + lt0Var.getList(16), null);
        rq0 rq0Var2 = (rq0) lt0Var.getCustom(12);
        rq0 rq0Var3 = (rq0) lt0Var.getCustom(12);
        i4Var.d(rq0Var2, new oh5.l(Integer.valueOf(rq0Var3 != null ? rq0Var3.getInteger(1) : 0), Long.valueOf(lt0Var.getLong(2))), al2Var, localObj.f119982x0);
        if (i16 > 0 && gVar != null) {
            lt0Var.set(22, Integer.valueOf(i16));
            lt0Var.set(21, gVar);
        }
        if (lt0Var.getInteger(7) == 0) {
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(xc3.r.INSTANCE.l());
            hs6Var.f401007f = nh5Var;
            rq0 rq0Var4 = (rq0) lt0Var.getCustom(12);
            if (rq0Var4 != null) {
                rq0Var4.set(2, new com.tencent.mm.protobuf.g(hs6Var.toByteArray()));
            }
            yo3.l.INSTANCE.b(540999689);
        }
        lVar.f66574a = lt0Var;
        mt0 mt0Var = new mt0();
        mt0Var.set(0, new kd());
        lVar.f66582i = 30000;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercomment";
        lVar.f66577d = 3906;
        lVar.f66575b = mt0Var;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        int i18;
        LinkedList list;
        LinkedList list2;
        cl2.k kVar;
        FinderItem finderItemH;
        mt0 resp = (mt0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderCommentCGI", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        ld0 ld0Var = this.f446424o;
        if (i16 == 0 && i17 == 0) {
            ql3.f.INSTANCE.idkeyStat(1279L, 15L, 1L, false);
            ld0Var.D0().setCreatetime(kc.a() / 1000);
            ld0Var.D0().setCommentId(resp.getLong(1));
            LinkedList linkedList = ld0Var.f119980p0;
            if (linkedList != null) {
                linkedList.clear();
            }
            LinkedList list3 = resp.getList(4);
            if (x8.L0(list3) || (finderItemH = (kVar = cl2.k.f24702a).h(ld0Var.field_feedId)) == null) {
                i18 = 2;
            } else {
                m2.j("FinderCommentCGI", "add CommentCount on " + finderItemH.getFeedObject().hashCode() + ", " + finderItemH.getId() + ", " + finderItemH.getCommentCount(), null);
                finderItemH.getCommentList().clear();
                finderItemH.getCommentList().addAll(list3);
                FinderExposeInfoChangeEvent finderExposeInfoChangeEvent = new FinderExposeInfoChangeEvent();
                long j16 = finderItemH.field_id;
                eb ebVar = finderExposeInfoChangeEvent.f51620g;
                ebVar.f212693a = j16;
                ud2 ud2Var = new ud2();
                ud2Var.set(0, finderItemH.getCommentList());
                ebVar.f212694b = ud2Var;
                finderExposeInfoChangeEvent.e();
                m2.j("FinderCommentCGI", "update expose commentList, add", null);
                kVar.n(finderItemH, cl2.j.f24692d);
                FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
                ka kaVar = feedUpdateEvent.f51600g;
                if (kaVar != null) {
                    kaVar.f213389a = finderItemH.field_id;
                }
                if (kaVar == null) {
                    i18 = 2;
                } else {
                    i18 = 2;
                    kaVar.f213390b = 2;
                }
                feedUpdateEvent.e();
            }
            ld0Var.field_state = i18;
            g30 g30Var = this.f446425p;
            if (g30Var != null) {
                FinderPostRefFeedCommentEvent finderPostRefFeedCommentEvent = new FinderPostRefFeedCommentEvent();
                tc tcVar = finderPostRefFeedCommentEvent.f51660g;
                if (tcVar != null) {
                    tcVar.f214153c = resp.getLong(1);
                }
                if (tcVar != null) {
                    tcVar.f214151a = g30Var.getLong(0);
                }
                if (tcVar != null) {
                    tcVar.f214152b = ld0Var.field_feedId;
                }
                finderPostRefFeedCommentEvent.e();
            }
            LinkedList linkedListV0 = ld0Var.V0();
            if (linkedListV0 != null) {
                Iterator it = linkedListV0.iterator();
                while (it.hasNext()) {
                    w6.h(((e30) it.next()).getString(0));
                }
            }
            LinkedList linkedListV02 = ld0Var.V0();
            if (linkedListV02 != null) {
                linkedListV02.clear();
            }
            e30 e30Var = (e30) resp.getCustom(5);
            if (e30Var != null) {
                m2.j("FinderCommentCGI", "update ImageUrl " + e30Var.getString(7) + e30Var.getString(8), null);
                z20 content_info = ld0Var.D0().getContent_info();
                if (content_info != null && (list2 = content_info.getList(1)) != null) {
                    list2.clear();
                }
                z20 content_info2 = ld0Var.D0().getContent_info();
                if (content_info2 != null && (list = content_info2.getList(1)) != null) {
                    list.add(e30Var);
                }
            }
        } else {
            ql3.f.INSTANCE.idkeyStat(1279L, 16L, 1L, false);
            ld0Var.field_state = 1;
        }
        xp2.d dVar = xp2.d.f425846a;
        dVar.h(i16, i17, str);
        dVar.d(i16, i17, a3.f181960a.getString(R.string.cpf));
        dVar.f(i16, i17, a3.f181960a.getString(R.string.cpd));
        FinderCommentChangeEvent finderCommentChangeEvent = new FinderCommentChangeEvent();
        long j17 = ld0Var.field_feedId;
        va vaVar = finderCommentChangeEvent.f51611g;
        vaVar.f214343a = j17;
        vaVar.f214344b = ld0Var.y0();
        int i19 = kd0.W;
        vaVar.f214345c = i19;
        vaVar.f214346d = ld0Var;
        finderCommentChangeEvent.e();
        m2.j("FinderCommentCGI", "postEvent, feedId:" + ld0Var.field_feedId + ", commentId:" + ld0Var.y0() + ", localId:" + ld0Var.field_localCommentId + ", opType:" + i19, null);
    }
}
