/*
 * Copyright (c) 2021-2024. Bernard Bou.
 */
package org.oewntk.model.relation

import org.junit.BeforeClass
import org.junit.Test
import org.oewntk.model.ModelInfo
import org.oewntk.model.SenseKey
import org.oewntk.model.SynsetId
import org.oewntk.yaml.`in`.LibTestsYamlCommon.model
import org.oewntk.yaml.`in`.LibTestsYamlCommon.ps

class TestRelationsOnSynsets {

    val synsetIds = listOf(
        "09297922-e",
        "09277520-n",
        "08579780-n",
        "08579991-e",
    )

    @Test
    fun testRelations() {
        synsetIds.forEach {
            val synset = model.synsetResolver(SynsetId(it))
            ps.println(synset)
            synset.relations?.forEach { (relation, targets) ->
                val resolved = targets.joinToString(prefix = "\n\t\t", separator = ",\n\t\t") {
                    if (it.isSynsetId)
                        model.synsetResolver(SynsetId(it.id)).toString()
                    else if (it.isSenseKey)
                        model.senseResolver(SenseKey(it.id)).toString()
                    else
                        throw IllegalArgumentException(it.id)
                }
                ps.println("\t$relation $resolved")
            }
        }
    }

    companion object {

        @JvmStatic
        @BeforeClass
        fun init() {
            model // eager
            //model.generateInverseRelations()
            println(ModelInfo.xCounts(model))
            println(ModelInfo.relations(model))
            println(ModelInfo.relationCounts(model))
        }
    }
}
