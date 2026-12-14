.class public Lk4/k;
.super Lcom/facebook/react/uimanager/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public constructor <init>(Lcom/facebook/react/uimanager/BaseViewManager;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/c;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, -0x1

    .line 11
    sparse-switch v0, :sswitch_data_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :sswitch_0
    const-string v0, "reset"

    .line 16
    .line 17
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-nez p2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v3, 0x3

    .line 25
    goto :goto_0

    .line 26
    :sswitch_1
    const-string v0, "pause"

    .line 27
    .line 28
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-nez p2, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v3, 0x2

    .line 36
    goto :goto_0

    .line 37
    :sswitch_2
    const-string v0, "play"

    .line 38
    .line 39
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-nez p2, :cond_2

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    move v3, v1

    .line 47
    goto :goto_0

    .line 48
    :sswitch_3
    const-string v0, "resume"

    .line 49
    .line 50
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-nez p2, :cond_3

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    move v3, v2

    .line 58
    :goto_0
    packed-switch v3, :pswitch_data_0

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :pswitch_0
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 63
    .line 64
    check-cast p0, Lk4/l;

    .line 65
    .line 66
    invoke-interface {p0, p1}, Lk4/l;->reset(Landroid/view/View;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :pswitch_1
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 71
    .line 72
    check-cast p0, Lk4/l;

    .line 73
    .line 74
    invoke-interface {p0, p1}, Lk4/l;->pause(Landroid/view/View;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :pswitch_2
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 79
    .line 80
    check-cast p0, Lk4/l;

    .line 81
    .line 82
    invoke-interface {p3, v2}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    invoke-interface {p3, v1}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    .line 87
    .line 88
    .line 89
    move-result p3

    .line 90
    invoke-interface {p0, p1, p2, p3}, Lk4/l;->play(Landroid/view/View;II)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :pswitch_3
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 95
    .line 96
    check-cast p0, Lk4/l;

    .line 97
    .line 98
    invoke-interface {p0, p1}, Lk4/l;->resume(Landroid/view/View;)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    nop

    .line 103
    :sswitch_data_0
    .sparse-switch
        -0x37b237d3 -> :sswitch_3
        0x348b34 -> :sswitch_2
        0x65825f6 -> :sswitch_1
        0x6761d4f -> :sswitch_0
    .end sparse-switch

    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public d(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, -0x1

    .line 10
    sparse-switch v0, :sswitch_data_0

    .line 11
    .line 12
    .line 13
    goto/16 :goto_0

    .line 14
    .line 15
    :sswitch_0
    const-string v0, "enableMergePathsAndroidForKitKatAndAbove"

    .line 16
    .line 17
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto/16 :goto_0

    .line 24
    .line 25
    :cond_0
    const/16 v2, 0x13

    .line 26
    .line 27
    goto/16 :goto_0

    .line 28
    .line 29
    :sswitch_1
    const-string v0, "resizeMode"

    .line 30
    .line 31
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    goto/16 :goto_0

    .line 38
    .line 39
    :cond_1
    const/16 v2, 0x12

    .line 40
    .line 41
    goto/16 :goto_0

    .line 42
    .line 43
    :sswitch_2
    const-string v0, "autoPlay"

    .line 44
    .line 45
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :cond_2
    const/16 v2, 0x11

    .line 54
    .line 55
    goto/16 :goto_0

    .line 56
    .line 57
    :sswitch_3
    const-string v0, "colorFilters"

    .line 58
    .line 59
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_3

    .line 64
    .line 65
    goto/16 :goto_0

    .line 66
    .line 67
    :cond_3
    const/16 v2, 0x10

    .line 68
    .line 69
    goto/16 :goto_0

    .line 70
    .line 71
    :sswitch_4
    const-string v0, "renderMode"

    .line 72
    .line 73
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_4

    .line 78
    .line 79
    goto/16 :goto_0

    .line 80
    .line 81
    :cond_4
    const/16 v2, 0xf

    .line 82
    .line 83
    goto/16 :goto_0

    .line 84
    .line 85
    :sswitch_5
    const-string v0, "enableSafeModeAndroid"

    .line 86
    .line 87
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-nez v0, :cond_5

    .line 92
    .line 93
    goto/16 :goto_0

    .line 94
    .line 95
    :cond_5
    const/16 v2, 0xe

    .line 96
    .line 97
    goto/16 :goto_0

    .line 98
    .line 99
    :sswitch_6
    const-string v0, "hardwareAccelerationAndroid"

    .line 100
    .line 101
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_6

    .line 106
    .line 107
    goto/16 :goto_0

    .line 108
    .line 109
    :cond_6
    const/16 v2, 0xd

    .line 110
    .line 111
    goto/16 :goto_0

    .line 112
    .line 113
    :sswitch_7
    const-string v0, "speed"

    .line 114
    .line 115
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-nez v0, :cond_7

    .line 120
    .line 121
    goto/16 :goto_0

    .line 122
    .line 123
    :cond_7
    const/16 v2, 0xc

    .line 124
    .line 125
    goto/16 :goto_0

    .line 126
    .line 127
    :sswitch_8
    const-string v0, "dummy"

    .line 128
    .line 129
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-nez v0, :cond_8

    .line 134
    .line 135
    goto/16 :goto_0

    .line 136
    .line 137
    :cond_8
    const/16 v2, 0xb

    .line 138
    .line 139
    goto/16 :goto_0

    .line 140
    .line 141
    :sswitch_9
    const-string v0, "loop"

    .line 142
    .line 143
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-nez v0, :cond_9

    .line 148
    .line 149
    goto/16 :goto_0

    .line 150
    .line 151
    :cond_9
    const/16 v2, 0xa

    .line 152
    .line 153
    goto/16 :goto_0

    .line 154
    .line 155
    :sswitch_a
    const-string v0, "sourceDotLottieURI"

    .line 156
    .line 157
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-nez v0, :cond_a

    .line 162
    .line 163
    goto/16 :goto_0

    .line 164
    .line 165
    :cond_a
    const/16 v2, 0x9

    .line 166
    .line 167
    goto/16 :goto_0

    .line 168
    .line 169
    :sswitch_b
    const-string v0, "textFiltersAndroid"

    .line 170
    .line 171
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-nez v0, :cond_b

    .line 176
    .line 177
    goto/16 :goto_0

    .line 178
    .line 179
    :cond_b
    const/16 v2, 0x8

    .line 180
    .line 181
    goto/16 :goto_0

    .line 182
    .line 183
    :sswitch_c
    const-string v0, "progress"

    .line 184
    .line 185
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-nez v0, :cond_c

    .line 190
    .line 191
    goto :goto_0

    .line 192
    :cond_c
    const/4 v2, 0x7

    .line 193
    goto :goto_0

    .line 194
    :sswitch_d
    const-string v0, "cacheComposition"

    .line 195
    .line 196
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    if-nez v0, :cond_d

    .line 201
    .line 202
    goto :goto_0

    .line 203
    :cond_d
    const/4 v2, 0x6

    .line 204
    goto :goto_0

    .line 205
    :sswitch_e
    const-string v0, "sourceName"

    .line 206
    .line 207
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    if-nez v0, :cond_e

    .line 212
    .line 213
    goto :goto_0

    .line 214
    :cond_e
    const/4 v2, 0x5

    .line 215
    goto :goto_0

    .line 216
    :sswitch_f
    const-string v0, "sourceJson"

    .line 217
    .line 218
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    if-nez v0, :cond_f

    .line 223
    .line 224
    goto :goto_0

    .line 225
    :cond_f
    const/4 v2, 0x4

    .line 226
    goto :goto_0

    .line 227
    :sswitch_10
    const-string v0, "applyOpacityToLayersAndroid"

    .line 228
    .line 229
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v0

    .line 233
    if-nez v0, :cond_10

    .line 234
    .line 235
    goto :goto_0

    .line 236
    :cond_10
    const/4 v2, 0x3

    .line 237
    goto :goto_0

    .line 238
    :sswitch_11
    const-string v0, "textFiltersIOS"

    .line 239
    .line 240
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    if-nez v0, :cond_11

    .line 245
    .line 246
    goto :goto_0

    .line 247
    :cond_11
    const/4 v2, 0x2

    .line 248
    goto :goto_0

    .line 249
    :sswitch_12
    const-string v0, "sourceURL"

    .line 250
    .line 251
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    if-nez v0, :cond_12

    .line 256
    .line 257
    goto :goto_0

    .line 258
    :cond_12
    const/4 v2, 0x1

    .line 259
    goto :goto_0

    .line 260
    :sswitch_13
    const-string v0, "imageAssetsFolder"

    .line 261
    .line 262
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v0

    .line 266
    if-nez v0, :cond_13

    .line 267
    .line 268
    goto :goto_0

    .line 269
    :cond_13
    move v2, v1

    .line 270
    :goto_0
    const/4 v0, 0x0

    .line 271
    packed-switch v2, :pswitch_data_0

    .line 272
    .line 273
    .line 274
    invoke-super {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/c;->d(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    return-void

    .line 278
    :pswitch_0
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 279
    .line 280
    check-cast p0, Lk4/l;

    .line 281
    .line 282
    if-nez p3, :cond_14

    .line 283
    .line 284
    goto :goto_1

    .line 285
    :cond_14
    check-cast p3, Ljava/lang/Boolean;

    .line 286
    .line 287
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 288
    .line 289
    .line 290
    move-result v1

    .line 291
    :goto_1
    invoke-interface {p0, p1, v1}, Lk4/l;->setEnableMergePathsAndroidForKitKatAndAbove(Landroid/view/View;Z)V

    .line 292
    .line 293
    .line 294
    return-void

    .line 295
    :pswitch_1
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 296
    .line 297
    check-cast p0, Lk4/l;

    .line 298
    .line 299
    if-nez p3, :cond_15

    .line 300
    .line 301
    goto :goto_2

    .line 302
    :cond_15
    move-object v0, p3

    .line 303
    check-cast v0, Ljava/lang/String;

    .line 304
    .line 305
    :goto_2
    invoke-interface {p0, p1, v0}, Lk4/l;->setResizeMode(Landroid/view/View;Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    return-void

    .line 309
    :pswitch_2
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 310
    .line 311
    check-cast p0, Lk4/l;

    .line 312
    .line 313
    if-nez p3, :cond_16

    .line 314
    .line 315
    goto :goto_3

    .line 316
    :cond_16
    check-cast p3, Ljava/lang/Boolean;

    .line 317
    .line 318
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 319
    .line 320
    .line 321
    move-result v1

    .line 322
    :goto_3
    invoke-interface {p0, p1, v1}, Lk4/l;->setAutoPlay(Landroid/view/View;Z)V

    .line 323
    .line 324
    .line 325
    return-void

    .line 326
    :pswitch_3
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 327
    .line 328
    check-cast p0, Lk4/l;

    .line 329
    .line 330
    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    .line 331
    .line 332
    invoke-interface {p0, p1, p3}, Lk4/l;->setColorFilters(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 333
    .line 334
    .line 335
    return-void

    .line 336
    :pswitch_4
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 337
    .line 338
    check-cast p0, Lk4/l;

    .line 339
    .line 340
    if-nez p3, :cond_17

    .line 341
    .line 342
    goto :goto_4

    .line 343
    :cond_17
    move-object v0, p3

    .line 344
    check-cast v0, Ljava/lang/String;

    .line 345
    .line 346
    :goto_4
    invoke-interface {p0, p1, v0}, Lk4/l;->setRenderMode(Landroid/view/View;Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    return-void

    .line 350
    :pswitch_5
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 351
    .line 352
    check-cast p0, Lk4/l;

    .line 353
    .line 354
    if-nez p3, :cond_18

    .line 355
    .line 356
    goto :goto_5

    .line 357
    :cond_18
    check-cast p3, Ljava/lang/Boolean;

    .line 358
    .line 359
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 360
    .line 361
    .line 362
    move-result v1

    .line 363
    :goto_5
    invoke-interface {p0, p1, v1}, Lk4/l;->setEnableSafeModeAndroid(Landroid/view/View;Z)V

    .line 364
    .line 365
    .line 366
    return-void

    .line 367
    :pswitch_6
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 368
    .line 369
    check-cast p0, Lk4/l;

    .line 370
    .line 371
    if-nez p3, :cond_19

    .line 372
    .line 373
    goto :goto_6

    .line 374
    :cond_19
    check-cast p3, Ljava/lang/Boolean;

    .line 375
    .line 376
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 377
    .line 378
    .line 379
    move-result v1

    .line 380
    :goto_6
    invoke-interface {p0, p1, v1}, Lk4/l;->setHardwareAccelerationAndroid(Landroid/view/View;Z)V

    .line 381
    .line 382
    .line 383
    return-void

    .line 384
    :pswitch_7
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 385
    .line 386
    check-cast p0, Lk4/l;

    .line 387
    .line 388
    if-nez p3, :cond_1a

    .line 389
    .line 390
    const-wide/16 p2, 0x0

    .line 391
    .line 392
    goto :goto_7

    .line 393
    :cond_1a
    check-cast p3, Ljava/lang/Double;

    .line 394
    .line 395
    invoke-virtual {p3}, Ljava/lang/Double;->doubleValue()D

    .line 396
    .line 397
    .line 398
    move-result-wide p2

    .line 399
    :goto_7
    invoke-interface {p0, p1, p2, p3}, Lk4/l;->setSpeed(Landroid/view/View;D)V

    .line 400
    .line 401
    .line 402
    return-void

    .line 403
    :pswitch_8
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 404
    .line 405
    check-cast p0, Lk4/l;

    .line 406
    .line 407
    check-cast p3, Lcom/facebook/react/bridge/ReadableMap;

    .line 408
    .line 409
    invoke-interface {p0, p1, p3}, Lk4/l;->setDummy(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 410
    .line 411
    .line 412
    return-void

    .line 413
    :pswitch_9
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 414
    .line 415
    check-cast p0, Lk4/l;

    .line 416
    .line 417
    if-nez p3, :cond_1b

    .line 418
    .line 419
    goto :goto_8

    .line 420
    :cond_1b
    check-cast p3, Ljava/lang/Boolean;

    .line 421
    .line 422
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 423
    .line 424
    .line 425
    move-result v1

    .line 426
    :goto_8
    invoke-interface {p0, p1, v1}, Lk4/l;->setLoop(Landroid/view/View;Z)V

    .line 427
    .line 428
    .line 429
    return-void

    .line 430
    :pswitch_a
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 431
    .line 432
    check-cast p0, Lk4/l;

    .line 433
    .line 434
    if-nez p3, :cond_1c

    .line 435
    .line 436
    goto :goto_9

    .line 437
    :cond_1c
    move-object v0, p3

    .line 438
    check-cast v0, Ljava/lang/String;

    .line 439
    .line 440
    :goto_9
    invoke-interface {p0, p1, v0}, Lk4/l;->setSourceDotLottieURI(Landroid/view/View;Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    return-void

    .line 444
    :pswitch_b
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 445
    .line 446
    check-cast p0, Lk4/l;

    .line 447
    .line 448
    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    .line 449
    .line 450
    invoke-interface {p0, p1, p3}, Lk4/l;->setTextFiltersAndroid(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 451
    .line 452
    .line 453
    return-void

    .line 454
    :pswitch_c
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 455
    .line 456
    check-cast p0, Lk4/l;

    .line 457
    .line 458
    if-nez p3, :cond_1d

    .line 459
    .line 460
    const/4 p2, 0x0

    .line 461
    goto :goto_a

    .line 462
    :cond_1d
    check-cast p3, Ljava/lang/Double;

    .line 463
    .line 464
    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    .line 465
    .line 466
    .line 467
    move-result p2

    .line 468
    :goto_a
    invoke-interface {p0, p1, p2}, Lk4/l;->setProgress(Landroid/view/View;F)V

    .line 469
    .line 470
    .line 471
    return-void

    .line 472
    :pswitch_d
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 473
    .line 474
    check-cast p0, Lk4/l;

    .line 475
    .line 476
    if-nez p3, :cond_1e

    .line 477
    .line 478
    goto :goto_b

    .line 479
    :cond_1e
    check-cast p3, Ljava/lang/Boolean;

    .line 480
    .line 481
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 482
    .line 483
    .line 484
    move-result v1

    .line 485
    :goto_b
    invoke-interface {p0, p1, v1}, Lk4/l;->setCacheComposition(Landroid/view/View;Z)V

    .line 486
    .line 487
    .line 488
    return-void

    .line 489
    :pswitch_e
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 490
    .line 491
    check-cast p0, Lk4/l;

    .line 492
    .line 493
    if-nez p3, :cond_1f

    .line 494
    .line 495
    goto :goto_c

    .line 496
    :cond_1f
    move-object v0, p3

    .line 497
    check-cast v0, Ljava/lang/String;

    .line 498
    .line 499
    :goto_c
    invoke-interface {p0, p1, v0}, Lk4/l;->setSourceName(Landroid/view/View;Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    return-void

    .line 503
    :pswitch_f
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 504
    .line 505
    check-cast p0, Lk4/l;

    .line 506
    .line 507
    if-nez p3, :cond_20

    .line 508
    .line 509
    goto :goto_d

    .line 510
    :cond_20
    move-object v0, p3

    .line 511
    check-cast v0, Ljava/lang/String;

    .line 512
    .line 513
    :goto_d
    invoke-interface {p0, p1, v0}, Lk4/l;->setSourceJson(Landroid/view/View;Ljava/lang/String;)V

    .line 514
    .line 515
    .line 516
    return-void

    .line 517
    :pswitch_10
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 518
    .line 519
    check-cast p0, Lk4/l;

    .line 520
    .line 521
    if-nez p3, :cond_21

    .line 522
    .line 523
    goto :goto_e

    .line 524
    :cond_21
    check-cast p3, Ljava/lang/Boolean;

    .line 525
    .line 526
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 527
    .line 528
    .line 529
    move-result v1

    .line 530
    :goto_e
    invoke-interface {p0, p1, v1}, Lk4/l;->setApplyOpacityToLayersAndroid(Landroid/view/View;Z)V

    .line 531
    .line 532
    .line 533
    return-void

    .line 534
    :pswitch_11
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 535
    .line 536
    check-cast p0, Lk4/l;

    .line 537
    .line 538
    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    .line 539
    .line 540
    invoke-interface {p0, p1, p3}, Lk4/l;->setTextFiltersIOS(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 541
    .line 542
    .line 543
    return-void

    .line 544
    :pswitch_12
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 545
    .line 546
    check-cast p0, Lk4/l;

    .line 547
    .line 548
    if-nez p3, :cond_22

    .line 549
    .line 550
    goto :goto_f

    .line 551
    :cond_22
    move-object v0, p3

    .line 552
    check-cast v0, Ljava/lang/String;

    .line 553
    .line 554
    :goto_f
    invoke-interface {p0, p1, v0}, Lk4/l;->setSourceURL(Landroid/view/View;Ljava/lang/String;)V

    .line 555
    .line 556
    .line 557
    return-void

    .line 558
    :pswitch_13
    iget-object p0, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 559
    .line 560
    check-cast p0, Lk4/l;

    .line 561
    .line 562
    if-nez p3, :cond_23

    .line 563
    .line 564
    goto :goto_10

    .line 565
    :cond_23
    move-object v0, p3

    .line 566
    check-cast v0, Ljava/lang/String;

    .line 567
    .line 568
    :goto_10
    invoke-interface {p0, p1, v0}, Lk4/l;->setImageAssetsFolder(Landroid/view/View;Ljava/lang/String;)V

    .line 569
    .line 570
    .line 571
    return-void

    .line 572
    nop

    .line 573
    :sswitch_data_0
    .sparse-switch
        -0x731ba534 -> :sswitch_13
        -0x653bd8ac -> :sswitch_12
        -0x609b00e1 -> :sswitch_11
        -0x5de0426b -> :sswitch_10
        -0x4243bc5d -> :sswitch_f
        -0x42422eba -> :sswitch_e
        -0x3ff56338 -> :sswitch_d
        -0x3bab3dd3 -> :sswitch_c
        -0x18a4377f -> :sswitch_b
        -0xc29f641 -> :sswitch_a
        0x32c6a4 -> :sswitch_9
        0x5b804a8 -> :sswitch_8
        0x6890047 -> :sswitch_7
        0x17c972c7 -> :sswitch_6
        0x470d217c -> :sswitch_5
        0x47293459 -> :sswitch_4
        0x54138718 -> :sswitch_3
        0x55bf6d83 -> :sswitch_2
        0x7a2cd077 -> :sswitch_1
        0x7dd7e061 -> :sswitch_0
    .end sparse-switch

    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
