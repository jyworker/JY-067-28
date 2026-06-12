package com.github.houbb.nlp.hanzi.similar.bs;

import com.github.houbb.nlp.hanzi.similar.core.SimilarDetail;
import org.junit.Assert;
import org.junit.Test;

/**
 * @author binbin.hou
 * @since 1.0.0
 */
public class HanziSimilarBsTest {

    @Test
    public void simpleTest() {
        double rate = HanziSimilarBs.newInstance()
                .jiegouRate(10)
                .sijiaoRate(8)
                .bushouRate(6)
                .bihuashuRate(2)
                .pinyinRate(1)
                .chaiziRate(8)
                // 初始化
                .init()
                .similar('末', '未');

        System.out.println(rate);
    }

    @Test
    public void similarWithDetailTest() {
        SimilarDetail detail = HanziSimilarBs.newInstance()
                .jiegouRate(10)
                .sijiaoRate(8)
                .bushouRate(6)
                .bihuashuRate(2)
                .pinyinRate(1)
                .chaiziRate(8)
                .init()
                .similarWithDetail('末', '未');

        System.out.println(detail);

        double expectedTotal = HanziSimilarBs.newInstance()
                .jiegouRate(10)
                .sijiaoRate(8)
                .bushouRate(6)
                .bihuashuRate(2)
                .pinyinRate(1)
                .chaiziRate(8)
                .init()
                .similar('末', '未');

        Assert.assertEquals(expectedTotal, detail.totalScore(), 0.0001);
        Assert.assertTrue(detail.sijiaoScore() >= 0);
        Assert.assertTrue(detail.jiegouScore() >= 0);
        Assert.assertTrue(detail.bushouScore() >= 0);
        Assert.assertTrue(detail.bihuashuScore() >= 0);
        Assert.assertTrue(detail.pinyinScore() >= 0);
        Assert.assertTrue(detail.chaiziScore() >= 0);
    }

    @Test
    public void similarWithDetailSameCharTest() {
        SimilarDetail detail = HanziSimilarBs.newInstance()
                .init()
                .similarWithDetail('李', '李');

        System.out.println("Same char detail: " + detail);

        Assert.assertEquals(1.0, detail.totalScore(), 0.0001);
        Assert.assertEquals(1.0, detail.sijiaoScore(), 0.0001);
        Assert.assertEquals(1.0, detail.jiegouScore(), 0.0001);
        Assert.assertEquals(1.0, detail.bushouScore(), 0.0001);
        Assert.assertEquals(1.0, detail.bihuashuScore(), 0.0001);
        Assert.assertEquals(1.0, detail.pinyinScore(), 0.0001);
        Assert.assertEquals(1.0, detail.chaiziScore(), 0.0001);
    }

    @Test
    public void similarDetailImmutableTest() {
        SimilarDetail detail = new SimilarDetail(0.8, 0.1, 0.2, 0.3, 0.05, 0.05, 0.1);

        Assert.assertEquals(0.8, detail.totalScore(), 0.0001);
        Assert.assertEquals(0.1, detail.sijiaoScore(), 0.0001);
        Assert.assertEquals(0.2, detail.jiegouScore(), 0.0001);
        Assert.assertEquals(0.3, detail.bushouScore(), 0.0001);
        Assert.assertEquals(0.05, detail.bihuashuScore(), 0.0001);
        Assert.assertEquals(0.05, detail.pinyinScore(), 0.0001);
        Assert.assertEquals(0.1, detail.chaiziScore(), 0.0001);

        SimilarDetail sameDetail = new SimilarDetail(0.8, 0.1, 0.2, 0.3, 0.05, 0.05, 0.1);
        Assert.assertEquals(detail, sameDetail);
        Assert.assertEquals(detail.hashCode(), sameDetail.hashCode());
    }

}
