package com.laddu.graphqlimpl

import com.laddu.graphqlimpl.graphqlzero.CreatePostMutation

fun CreatePostMutation.CreatePost.toPost(): Post {
    return Post(
        id = this.id,
        title = this.title,
        body = this.body
    )
}