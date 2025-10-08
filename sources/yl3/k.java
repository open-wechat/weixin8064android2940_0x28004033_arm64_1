package yl3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class k {
    public k(kotlin.jvm.internal.i iVar) {
    }

    public final s a(int i16, Object obj) {
        if (i16 == 0) {
            return null;
        }
        if (obj == null) {
            return (s) ((LinkedHashMap) s.f437698c).get(Integer.valueOf(i16));
        }
        Map map = s.f437699d;
        Integer numValueOf = Integer.valueOf(i16);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object linkedHashSet = linkedHashMap.get(numValueOf);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            linkedHashMap.put(numValueOf, linkedHashSet);
        }
        Set set = (Set) linkedHashSet;
        set.add(obj);
        m2.j("MicroMsg.RingtoneDataLoader", "obtain type:" + i16 + ", holder:" + obj + ", refCount:" + set.size(), null);
        Map map2 = s.f437698c;
        Integer numValueOf2 = Integer.valueOf(i16);
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) map2;
        Object zVar = linkedHashMap2.get(numValueOf2);
        if (zVar == null) {
            zVar = i16 == 1 ? new z() : new u();
            linkedHashMap2.put(numValueOf2, zVar);
        }
        return (s) zVar;
    }
}
