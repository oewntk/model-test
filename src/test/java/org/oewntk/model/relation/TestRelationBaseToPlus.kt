/*
 * Copyright (c) 2021-2024. Bernard Bou.
 */
package org.oewntk.model.relation

import org.junit.BeforeClass
import org.junit.Test
import org.oewntk.model.*
import org.oewntk.yaml.`in`.LibTestsYamlCommon.model

class TestRelationBaseToPlus {

    val someRelations = listOf(
        Relation("domain_region"),
        Relation("domain_topic"),
        Relation("has_domain_region"),
        Relation("has_domain_topic"),

        Relation("holo_member"),
        Relation("holo_part"),
        Relation("mero_member"),
        Relation("mero_part"),
    )
    val synsetRelations = Relation.SYNSET_RELATIONS
    val senseRelations = Relation.SENSE_RELATIONS

    @Test
    fun testBaseSynsetRelationThatHavePlusTargets() {
        synsetRelations.forEach { r ->
            val targets = getBaseSynsetRelationTargets(Relation(r))
                .filter {
                    it.isSynsetId && it.synsetId.isDefinedInPlus() ||
                            it.isSenseKey && model.senseResolver(it.senseKey).synsetId.isDefinedInPlus()
                }

            assert(targets.isEmpty()) {
                println("${r.uppercase()} ${targets.size} targets")
                println(targets)
            }
        }
    }

    @Test
    fun testBaseSenseRelationThatHavePlusTargets() {
        senseRelations.forEach { r ->
            val targets = getBaseSenseRelationTargets(Relation(r))
                .filter {
                    it.isSynsetId && it.synsetId.isDefinedInPlus() ||
                            it.isSenseKey && it.senseKey.isDefinedInPlus()
                }

            assert(targets.isEmpty()) {
                println("${r.uppercase()} ${targets.size} targets")
                println(targets)
            }
        }
    }

    private fun Synset.isDefinedInPlus(): Boolean = type == SynsetType.E

    private fun Sense.isDefinedInPlus(): Boolean = synsetId.isDefinedInPlus()

    private fun SynsetId.isDefinedInPlus(): Boolean = model.synsetResolver(this).isDefinedInPlus()

    private fun SenseKey.isDefinedInPlus(): Boolean = model.senseResolver(this).synsetId.isDefinedInPlus()

    fun getBaseSynsetRelationTargets(relation: Relation): List<RelationTarget> {
        return model.synsets
            .asSequence()
            .filterNot { it.isDefinedInPlus() }
            .mapNotNull { it.relations }
            .mapNotNull { it[relation] }
            .flatten()
            .toSet()
            .sorted()
    }

    fun getBaseSenseRelationTargets(relation: Relation): List<RelationTarget> {
        return model.senses
            .asSequence()
            .filterNot { it.isDefinedInPlus() }
            .mapNotNull { it.relations }
            .mapNotNull { it[relation] }
            .flatten()
            .toSet()
            .sorted()
    }

    companion object {

        @JvmStatic
        @BeforeClass
        fun init() {
            //model.generateInverseRelations()
            model // eager
            println(ModelInfo.relations(model))
            println(ModelInfo.relationCounts(model))
        }
    }
}
