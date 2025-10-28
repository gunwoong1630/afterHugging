package com.afterhugging.afterhugging.story.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record BreakupStoryCommentContent(@NotEmpty @Size(max = 300) String content) {
}
