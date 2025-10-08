package z52;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import kotlin.jvm.internal.o;
import wq4.b70;
import wq4.jo1;
import wq4.jv2;
import wq4.oo1;
import wq4.r56;
import wq4.sf4;

/* loaded from: classes3.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float a(java.lang.String r17, java.util.List r18, wq4.d70 r19) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z52.f.a(java.lang.String, java.util.List, wq4.d70):float");
    }

    public final h b(jo1 finderLiveGift) {
        o.g(finderLiveGift, "finderLiveGift");
        h hVar = new h();
        hVar.field_rewardProductId = finderLiveGift.getString(0);
        hVar.field_businessType = finderLiveGift.getInteger(1);
        hVar.field_thumbnailFileUrl = finderLiveGift.getString(2);
        String string = finderLiveGift.getString(3);
        if (string == null) {
            string = "";
        }
        hVar.field_previewPagUrl = string;
        String string2 = finderLiveGift.getString(4);
        if (string2 == null) {
            string2 = "";
        }
        hVar.field_animationPagUrl = string2;
        hVar.field_thumbnailMd5 = finderLiveGift.getString(5);
        hVar.field_previewPagMd5 = finderLiveGift.getString(6);
        hVar.field_animationPagMd5 = finderLiveGift.getString(7);
        hVar.field_giftType = finderLiveGift.getInteger(10);
        hVar.field_flag = finderLiveGift.getInteger(12);
        hVar.field_unlockIntimacyLevel = finderLiveGift.getInteger(11);
        hVar.field_name = finderLiveGift.getString(8);
        hVar.field_price = finderLiveGift.getFloat(9);
        String string3 = finderLiveGift.getString(13);
        hVar.field_landscapePagUrl = string3 != null ? string3 : "";
        hVar.field_landscapePagMd5 = finderLiveGift.getString(14);
        com.tencent.mm.protobuf.g byteString = finderLiveGift.getByteString(15);
        hVar.field_customInfo = byteString != null ? byteString.f181696a : null;
        hVar.field_globalUnlockLevel = finderLiveGift.getInteger(16);
        hVar.field_tagColor = finderLiveGift.getString(17);
        hVar.field_tagText = finderLiveGift.getString(18);
        hVar.field_batchConfigLive = (oo1) finderLiveGift.getCustom(23);
        hVar.field_description = finderLiveGift.getString(24);
        hVar.field_jumpInfo = (FinderJumpInfo) finderLiveGift.getCustom(25);
        hVar.field_needUnlock = finderLiveGift.getBoolean(26) ? 1 : 0;
        hVar.field_disableCombo = finderLiveGift.getBoolean(27);
        sf4 sf4Var = new sf4();
        sf4Var.getList(0).addAll(finderLiveGift.getList(28));
        hVar.field_multiAnimationList = sf4Var;
        r56 r56Var = (r56) finderLiveGift.getCustom(29);
        if (r56Var == null) {
            r56Var = new r56();
        }
        hVar.field_switchSkinInfo = r56Var;
        b70 b70Var = (b70) finderLiveGift.getCustom(30);
        if (b70Var == null) {
            b70Var = new b70();
        }
        hVar.field_customGiftInfo = b70Var;
        hVar.field_freeGiftSeq = finderLiveGift.getInteger(31);
        hVar.field_foregroundInfo = (jv2) finderLiveGift.getCustom(32);
        hVar.field_use_rfx_pag = finderLiveGift.getBoolean(33);
        return hVar;
    }
}
