package com.example.vkapplication.data.mapper

import com.example.vkapplication.data.dto.WhatNewItemDto
import com.example.vkapplication.domain.WhatNewItem

fun WhatNewItemDto.toWhatNewItemDtoDomain(): WhatNewItem =
    WhatNewItem(
    version = version,
    changes = changes
)