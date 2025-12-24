package com.hiralpractical.data.model


data class RepoDto(
    val id: Long,
    val name: String,
    val full_name: String,
    val description: String?,
    val html_url: String,
    val fork: Boolean,
    val stargazers_count: Int,
    val language: String?,
    val updated_at: String,
    val owner: OwnerDto
) {
    fun toDomain(): Repo {
        return Repo(
            id = id,
            name = name,
            description = description,
            ownerName = owner.login,
            ownerAvatar = owner.avatar_url,
            stars = stargazers_count,
            language = language,
            updatedAt = updated_at,
            repoUrl = html_url
        )
    }
}

data class OwnerDto(
    val login: String,
    val avatar_url: String
)

data class Repo(
    val id: Long,
    val name: String,
    val description: String?,
    val ownerName: String,
    val ownerAvatar: String,
    val stars: Int,
    val language: String?,
    val updatedAt: String,
    val repoUrl: String
)

