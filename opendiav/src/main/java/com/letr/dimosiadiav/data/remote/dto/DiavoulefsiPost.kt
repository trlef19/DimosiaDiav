package com.letr.dimosiadiav.data.remote.dto

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.format
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

/**Βοηθητικό αντικείμενο για μετατροπή από string σε date*/
object LocalDateTimeSerializer : KSerializer<LocalDateTime> {
     val formatter = LocalDateTime.Format {
        year()
        chars("-")
        monthNumber()
        chars("-")
        day()
        chars(" ")
        hour()
        chars(":")
        minute()
        chars(":")
        second()
    }

    override val descriptor: SerialDescriptor = PrimitiveSerialDescriptor("LocalDateTime", PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: LocalDateTime) { encoder.encodeString(value.format(formatter)) }

    override fun deserialize(decoder: Decoder): LocalDateTime {
        val string = decoder.decodeString()
        return try {
            LocalDateTime.parse(string, formatter)
        } catch (_: Exception) {
            LocalDateTime.parse(string.replace(" ", "T"))
        }
    }
}

object NullableLocalDateTimeSerializer : KSerializer<LocalDateTime?> {
    override val descriptor: SerialDescriptor = PrimitiveSerialDescriptor("NullableLocalDateTime", PrimitiveKind.STRING)

    @OptIn(ExperimentalSerializationApi::class)
    override fun serialize(encoder: Encoder, value: LocalDateTime?) {
        if (value != null) {
            encoder.encodeString(value.format(LocalDateTimeSerializer.formatter))
        } else {
            encoder.encodeNull()
        }
    }

    override fun deserialize(decoder: Decoder): LocalDateTime? {
        val jsonDecoder = decoder as? JsonDecoder
        if (jsonDecoder != null) {
            val element = jsonDecoder.decodeJsonElement()
            if ((element !is JsonPrimitive) || (!element.isString)) return null
            val string = element.content
            if (string.isBlank() || string == "false") return null
            return try {
                LocalDateTime.parse(string, LocalDateTimeSerializer.formatter)
            } catch (_: Exception) {
                try {
                    LocalDateTime.parse(string.replace(" ", "T"))
                } catch (_: Exception) {
                    null
                }
            }
        }
        return try {
            val string = decoder.decodeString()
            LocalDateTime.parse(string, LocalDateTimeSerializer.formatter)
        } catch (_: Exception) {
            null
        }
    }
}


object PartsListSerializer : KSerializer<List<Parts>?> {
    override val descriptor: SerialDescriptor = JsonElement.serializer().descriptor

    @OptIn(ExperimentalSerializationApi::class)
    override fun serialize(encoder: Encoder, value: List<Parts>?) {
        if (value != null) {
            encoder.encodeSerializableValue(ListSerializer(Parts.serializer()), value)
        } else {
            encoder.encodeNull()
        }
    }

    override fun deserialize(decoder: Decoder): List<Parts>? {
        val jsonDecoder = decoder as? JsonDecoder ?: return null
        val element = jsonDecoder.decodeJsonElement()
        if (element !is JsonArray) {
            return null
        }
        return jsonDecoder.json.decodeFromJsonElement(ListSerializer(Parts.serializer()), element)
    }
}



object ChaptersListSerializer : KSerializer<List<Chapter>?> {
    override val descriptor: SerialDescriptor = JsonElement.serializer().descriptor

    @OptIn(ExperimentalSerializationApi::class)
    override fun serialize(encoder: Encoder, value: List<Chapter>?) {
        if (value != null) {
            encoder.encodeSerializableValue(ListSerializer(Chapter.serializer()), value)
        } else {
            encoder.encodeNull()
        }
    }

    override fun deserialize(decoder: Decoder): List<Chapter>? {
        val jsonDecoder = decoder as? JsonDecoder ?: return null
        val element = jsonDecoder.decodeJsonElement()
        if (element !is JsonArray) {
            return null
        }
        return jsonDecoder.json.decodeFromJsonElement(ListSerializer(Chapter.serializer()), element)
    }
}

object ArticlesListSerializer : KSerializer<List<Article>?> {
    override val descriptor: SerialDescriptor = JsonElement.serializer().descriptor

    @OptIn(ExperimentalSerializationApi::class)
    override fun serialize(encoder: Encoder, value: List<Article>?) {
        if (value != null) {
            encoder.encodeSerializableValue(ListSerializer(Article.serializer()), value)
        } else {
            encoder.encodeNull()
        }
    }


    override fun deserialize(decoder: Decoder): List<Article>? {
        val jsonDecoder = decoder as? JsonDecoder ?: return null
        val element = jsonDecoder.decodeJsonElement()
        if (element !is JsonArray) {
            return null
        }
        return jsonDecoder.json.decodeFromJsonElement(ListSerializer(Article.serializer()), element)
    }
}

object NullableInvitationalParticipationTextSerializer : KSerializer<InvitationalParticipationText?> {
    override val descriptor: SerialDescriptor = JsonElement.serializer().descriptor

    @OptIn(ExperimentalSerializationApi::class)
    override fun serialize(encoder: Encoder, value: InvitationalParticipationText?) {
        if (value != null) {
            encoder.encodeSerializableValue(InvitationalParticipationText.serializer(), value)
        } else {
            encoder.encodeNull()
        }
    }

    override fun deserialize(decoder: Decoder): InvitationalParticipationText? {
        val jsonDecoder = decoder as? JsonDecoder ?: return null
        val element = jsonDecoder.decodeJsonElement()
        if (element !is JsonObject) {
            return null
        }
        return jsonDecoder.json.decodeFromJsonElement(InvitationalParticipationText.serializer(), element)
    }
}

object NullableCommentsSerializer : KSerializer<Comments?> {
    override val descriptor: SerialDescriptor = JsonElement.serializer().descriptor

    @OptIn(ExperimentalSerializationApi::class)
    override fun serialize(encoder: Encoder, value: Comments?) {
        if (value != null) {
            encoder.encodeSerializableValue(Comments.serializer(), value)
        } else {
            encoder.encodeNull()
        }
    }

    override fun deserialize(decoder: Decoder): Comments? {
        val jsonDecoder = decoder as? JsonDecoder ?: return null
        val element = jsonDecoder.decodeJsonElement()
        if (element !is JsonObject) {
            return null
        }
        return jsonDecoder.json.decodeFromJsonElement(Comments.serializer(), element)
    }
}

/**Μία κλάση που αντικατοπτρίζει τις τιμές που επιστρέφει το API.
 * @param id ο μοναδικός κωδικός της ανάρτησης
 * @param title ο τίτλος της ανάρτησης
 * @param permalink ο σύνδεσμος της ανάρτησης
 * @param date_gmt ημερομηνία ανάρτησης
 * @param site_id ο κωδικός του φορέα που το ανήρτησε
 * @param site_name το όνομα του φορέα που το ανήρτησε
 * @param completion_date η ημερομηνία που ολοκληρώθηκε η ανάρτηση
 * @param acf_fields βοηθητική κλάση για τις ημερομηνίες*/
//@Parcelize
@Serializable
data class DiavoulefsiPost(
    val id: Int,
    val title: String,
    val permalink: String,
    @Serializable(with = LocalDateTimeSerializer::class)
    val date_gmt: LocalDateTime,
    val site_id: Int,
    val site_name: String,
    val status: List<String>,
    @Serializable(with = NullableLocalDateTimeSerializer::class)
    val completion_date: LocalDateTime?,
    val acf_fields: AcfFields,
    @Serializable(with = NullableCommentsSerializer::class)
    val comments: Comments? = null
)// : Parcelable

/**Βοηθητική κλάση με ημερομηνίες
 * @param publish_date ημερομηνία δημοσίευσης
 * @param expiry_date ημερομηνία λήξης*/
@Serializable
//@Parcelize
data class AcfFields(
    @Serializable(with = LocalDateTimeSerializer::class)
    val publish_date: LocalDateTime,
    @Serializable(with = LocalDateTimeSerializer::class)
    val expiry_date: LocalDateTime,
    @Serializable(with = PartsListSerializer::class)
    val parts: List<Parts>? = null,
    @Serializable(with = NullableInvitationalParticipationTextSerializer::class)
    val invitational_participation_text: InvitationalParticipationText? = null
)// : Parcelable
//https://opengov.gr/wp-json/opengov/v1/post/1646?site_id=33

@Serializable
//@Parcelize
data class InvitationalParticipationText(
    val title: String,
    val content: String
)// : Parcelable

/**Βοηθητική κλάση για τα μέρη μιας διαβούλευσης
 * @param part_title τίτλος ενός μέρους
 * @param chapters τα κεφαλαία που περιλαμβάνει*/
@Serializable
//@Parcelize
data class Parts(
    val part_title: String,
    @Serializable(with = ChaptersListSerializer::class)
    val chapters: List<Chapter>? = null
)// : Parcelable

/**Βοηθητική κλάση για άρθρο ενός κεφαλαίου
 * @param title τίτλος ενός άρθρου
 * @param content το κείμενο ενός άρθρου
 * @param unique_id το μοναδικό αναγνωριστικό ενός άρθρου*/
@Serializable
data class Article(
    val title: String,
    val content: String,
    val unique_id: String
)
/**Βοηθητική κλάση για κεφάλαια
 * @param chapter_title τίτλος κεφαλαίου
 * @param articles λίστα των άρθρων ενός κεφαλαίου*/
@Serializable
data class Chapter(
    val chapter_title: String,
    @Serializable(with = ArticlesListSerializer::class)
    val articles: List<Article>? = null
)
@Serializable
//@Parcelize
data class Comments(
    val total: Int
)// : Parcelable