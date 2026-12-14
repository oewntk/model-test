/*
 * Copyright (c) 2021-2024. Bernard Bou.
 */
package org.oewntk.model.relation

import org.junit.BeforeClass
import org.junit.Test
import org.oewntk.model.ModelInfo
import org.oewntk.model.Relation
import org.oewntk.model.RelationTarget
import org.oewntk.model.SynsetType
import org.oewntk.yaml.`in`.LibTestsYamlCommon.model
import org.oewntk.yaml.`in`.LibTestsYamlCommon.ps

class TestRelationOverview {

    @Test
    fun testRelations() {
        val report = ModelInfo.relations(model)
        ps.println(report)
    }

    @Test
    fun testSynsetRelationsList() {
        val synsetRelations = model.synsets
            .mapNotNull { it.relations }
            .flatMap { it.keys }
            .sorted()
            .distinct()
        println(synsetRelations)
    }

    @Test
    fun testSenseRelationsList() {
        val senseRelations = model.senses
            .mapNotNull { it.relations }
            .flatMap { it.keys }
            .sorted()
            .distinct()
        println(senseRelations)
    }

    val relations = listOf(
        Relation("domain_region"),
        Relation("domain_topic"),
        Relation("has_domain_region"),
        Relation("has_domain_topic"),

        Relation("holo_member"),
        Relation("holo_part"),
        Relation("mero_member"),
        Relation("mero_part"),
    )

    @Test
    fun testSenseRelationTargets() {
        relations.forEach {
            val targets = getSenseRelationTargets(it)
            println("${it.id.uppercase()} ${targets.size} targets")
            println(targets)
        }
    }

    @Test
    fun testSynsetRelationTargets() {
        relations.forEach {
            val targets = getSynsetRelationTargets(it)
            println("${it.id.uppercase()} ${targets.size} targets")
            println(targets)
        }
    }

    @Test
    fun testPlusSynsetRelationTargets() {
        relations.forEach {
            val targets = getPlusSynsetRelationTargets(it)
            println("${it.id.uppercase()} ${targets.size} targets")
            println(targets)
        }
    }

    @Test
    fun testBaseSynsetRelationTargets() {
        relations.forEach {
            val targets = getBaseSynsetRelationTargets(it)
            println("${it.id.uppercase()} ${targets.size} targets")
            println(targets)
        }
    }

    fun getSenseRelationTargets(relation: Relation): List<RelationTarget> {
        return model.senses
            .asSequence()
            .mapNotNull { it.relations }
            .mapNotNull { it[relation] }
            .flatten()
            .toSet()
            .sorted()
    }

    fun getSynsetRelationTargets(relation: Relation): List<RelationTarget> {
        return model.synsets
            .asSequence()
            .mapNotNull { it.relations }
            .mapNotNull { it[relation] }
            .flatten()
            .toSet()
            .sorted()
    }

    fun getPlusSynsetRelationTargets(relation: Relation): List<RelationTarget> {
        return model.synsets
            .asSequence()
            .filter { it.type == SynsetType.E }
            .mapNotNull { it.relations }
            .mapNotNull { it[relation] }
            .flatten()
            .toSet()
            .sorted()
    }

    fun getBaseSynsetRelationTargets(relation: Relation): List<RelationTarget> {
        return model.synsets
            .asSequence()
            .filterNot { it.type == SynsetType.E }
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
            model // eager
            println(ModelInfo.relations(model))
            println(ModelInfo.relationCounts(model))
        }
    }
}
