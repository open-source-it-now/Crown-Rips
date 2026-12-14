.class Landroidx/core/app/l;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroidx/core/app/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/app/l$e;,
        Landroidx/core/app/l$c;,
        Landroidx/core/app/l$a;,
        Landroidx/core/app/l$b;,
        Landroidx/core/app/l$d;,
        Landroidx/core/app/l$f;,
        Landroidx/core/app/l$g;,
        Landroidx/core/app/l$h;,
        Landroidx/core/app/l$i;
    }
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroid/app/Notification$Builder;

.field private final c:Landroidx/core/app/k$e;

.field private d:Landroid/widget/RemoteViews;

.field private e:Landroid/widget/RemoteViews;

.field private final f:Ljava/util/List;

.field private final g:Landroid/os/Bundle;

.field private h:I

.field private i:Landroid/widget/RemoteViews;


# direct methods
.method constructor <init>(Landroidx/core/app/k$e;)V
    .locals 12

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/core/app/l;->f:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Landroid/os/Bundle;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Landroidx/core/app/l;->g:Landroid/os/Bundle;

    .line 17
    .line 18
    iput-object p1, p0, Landroidx/core/app/l;->c:Landroidx/core/app/k$e;

    .line 19
    .line 20
    iget-object v0, p1, Landroidx/core/app/k$e;->a:Landroid/content/Context;

    .line 21
    .line 22
    iput-object v0, p0, Landroidx/core/app/l;->a:Landroid/content/Context;

    .line 23
    .line 24
    iget-object v1, p1, Landroidx/core/app/k$e;->L:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v0, v1}, Landroidx/core/app/l$e;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iput-object v1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 31
    .line 32
    iget-object v2, p1, Landroidx/core/app/k$e;->S:Landroid/app/Notification;

    .line 33
    .line 34
    iget-wide v3, v2, Landroid/app/Notification;->when:J

    .line 35
    .line 36
    invoke-virtual {v1, v3, v4}, Landroid/app/Notification$Builder;->setWhen(J)Landroid/app/Notification$Builder;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    iget v4, v2, Landroid/app/Notification;->icon:I

    .line 41
    .line 42
    iget v5, v2, Landroid/app/Notification;->iconLevel:I

    .line 43
    .line 44
    invoke-virtual {v3, v4, v5}, Landroid/app/Notification$Builder;->setSmallIcon(II)Landroid/app/Notification$Builder;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    iget-object v4, v2, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 49
    .line 50
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setContent(Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    iget-object v4, v2, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    .line 55
    .line 56
    iget-object v5, p1, Landroidx/core/app/k$e;->j:Landroid/widget/RemoteViews;

    .line 57
    .line 58
    invoke-virtual {v3, v4, v5}, Landroid/app/Notification$Builder;->setTicker(Ljava/lang/CharSequence;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    iget-object v4, v2, Landroid/app/Notification;->vibrate:[J

    .line 63
    .line 64
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    iget v4, v2, Landroid/app/Notification;->ledARGB:I

    .line 69
    .line 70
    iget v5, v2, Landroid/app/Notification;->ledOnMS:I

    .line 71
    .line 72
    iget v6, v2, Landroid/app/Notification;->ledOffMS:I

    .line 73
    .line 74
    invoke-virtual {v3, v4, v5, v6}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    iget v4, v2, Landroid/app/Notification;->flags:I

    .line 79
    .line 80
    const/4 v5, 0x2

    .line 81
    and-int/2addr v4, v5

    .line 82
    const/4 v6, 0x1

    .line 83
    const/4 v7, 0x0

    .line 84
    if-eqz v4, :cond_0

    .line 85
    .line 86
    move v4, v6

    .line 87
    goto :goto_0

    .line 88
    :cond_0
    move v4, v7

    .line 89
    :goto_0
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    iget v4, v2, Landroid/app/Notification;->flags:I

    .line 94
    .line 95
    and-int/lit8 v4, v4, 0x8

    .line 96
    .line 97
    if-eqz v4, :cond_1

    .line 98
    .line 99
    move v4, v6

    .line 100
    goto :goto_1

    .line 101
    :cond_1
    move v4, v7

    .line 102
    :goto_1
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setOnlyAlertOnce(Z)Landroid/app/Notification$Builder;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    iget v4, v2, Landroid/app/Notification;->flags:I

    .line 107
    .line 108
    and-int/lit8 v4, v4, 0x10

    .line 109
    .line 110
    if-eqz v4, :cond_2

    .line 111
    .line 112
    move v4, v6

    .line 113
    goto :goto_2

    .line 114
    :cond_2
    move v4, v7

    .line 115
    :goto_2
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setAutoCancel(Z)Landroid/app/Notification$Builder;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    iget v4, v2, Landroid/app/Notification;->defaults:I

    .line 120
    .line 121
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    iget-object v4, p1, Landroidx/core/app/k$e;->e:Ljava/lang/CharSequence;

    .line 126
    .line 127
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    iget-object v4, p1, Landroidx/core/app/k$e;->f:Ljava/lang/CharSequence;

    .line 132
    .line 133
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    iget-object v4, p1, Landroidx/core/app/k$e;->l:Ljava/lang/CharSequence;

    .line 138
    .line 139
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setContentInfo(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    iget-object v4, p1, Landroidx/core/app/k$e;->h:Landroid/app/PendingIntent;

    .line 144
    .line 145
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    iget-object v4, v2, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    .line 150
    .line 151
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setDeleteIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    iget-object v4, p1, Landroidx/core/app/k$e;->i:Landroid/app/PendingIntent;

    .line 156
    .line 157
    iget v8, v2, Landroid/app/Notification;->flags:I

    .line 158
    .line 159
    and-int/lit16 v8, v8, 0x80

    .line 160
    .line 161
    if-eqz v8, :cond_3

    .line 162
    .line 163
    move v8, v6

    .line 164
    goto :goto_3

    .line 165
    :cond_3
    move v8, v7

    .line 166
    :goto_3
    invoke-virtual {v3, v4, v8}, Landroid/app/Notification$Builder;->setFullScreenIntent(Landroid/app/PendingIntent;Z)Landroid/app/Notification$Builder;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    iget v4, p1, Landroidx/core/app/k$e;->m:I

    .line 171
    .line 172
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setNumber(I)Landroid/app/Notification$Builder;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    iget v4, p1, Landroidx/core/app/k$e;->u:I

    .line 177
    .line 178
    iget v8, p1, Landroidx/core/app/k$e;->v:I

    .line 179
    .line 180
    iget-boolean v9, p1, Landroidx/core/app/k$e;->w:Z

    .line 181
    .line 182
    invoke-virtual {v3, v4, v8, v9}, Landroid/app/Notification$Builder;->setProgress(IIZ)Landroid/app/Notification$Builder;

    .line 183
    .line 184
    .line 185
    iget-object v3, p1, Landroidx/core/app/k$e;->k:Landroidx/core/graphics/drawable/IconCompat;

    .line 186
    .line 187
    const/4 v4, 0x0

    .line 188
    if-nez v3, :cond_4

    .line 189
    .line 190
    move-object v0, v4

    .line 191
    goto :goto_4

    .line 192
    :cond_4
    invoke-virtual {v3, v0}, Landroidx/core/graphics/drawable/IconCompat;->m(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    :goto_4
    invoke-static {v1, v0}, Landroidx/core/app/l$c;->b(Landroid/app/Notification$Builder;Landroid/graphics/drawable/Icon;)Landroid/app/Notification$Builder;

    .line 197
    .line 198
    .line 199
    iget-object v0, p1, Landroidx/core/app/k$e;->r:Ljava/lang/CharSequence;

    .line 200
    .line 201
    invoke-virtual {v1, v0}, Landroid/app/Notification$Builder;->setSubText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    iget-boolean v1, p1, Landroidx/core/app/k$e;->p:Z

    .line 206
    .line 207
    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setUsesChronometer(Z)Landroid/app/Notification$Builder;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    iget v1, p1, Landroidx/core/app/k$e;->n:I

    .line 212
    .line 213
    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    .line 214
    .line 215
    .line 216
    iget-object v0, p1, Landroidx/core/app/k$e;->b:Ljava/util/ArrayList;

    .line 217
    .line 218
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    if-eqz v1, :cond_5

    .line 227
    .line 228
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    check-cast v1, Landroidx/core/app/k$a;

    .line 233
    .line 234
    invoke-direct {p0, v1}, Landroidx/core/app/l;->b(Landroidx/core/app/k$a;)V

    .line 235
    .line 236
    .line 237
    goto :goto_5

    .line 238
    :cond_5
    iget-object v0, p1, Landroidx/core/app/k$e;->E:Landroid/os/Bundle;

    .line 239
    .line 240
    if-eqz v0, :cond_6

    .line 241
    .line 242
    iget-object v1, p0, Landroidx/core/app/l;->g:Landroid/os/Bundle;

    .line 243
    .line 244
    invoke-virtual {v1, v0}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 245
    .line 246
    .line 247
    :cond_6
    iget-object v0, p1, Landroidx/core/app/k$e;->I:Landroid/widget/RemoteViews;

    .line 248
    .line 249
    iput-object v0, p0, Landroidx/core/app/l;->d:Landroid/widget/RemoteViews;

    .line 250
    .line 251
    iget-object v0, p1, Landroidx/core/app/k$e;->J:Landroid/widget/RemoteViews;

    .line 252
    .line 253
    iput-object v0, p0, Landroidx/core/app/l;->e:Landroid/widget/RemoteViews;

    .line 254
    .line 255
    iget-object v0, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 256
    .line 257
    iget-boolean v1, p1, Landroidx/core/app/k$e;->o:Z

    .line 258
    .line 259
    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setShowWhen(Z)Landroid/app/Notification$Builder;

    .line 260
    .line 261
    .line 262
    iget-object v0, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 263
    .line 264
    iget-boolean v1, p1, Landroidx/core/app/k$e;->A:Z

    .line 265
    .line 266
    invoke-static {v0, v1}, Landroidx/core/app/l$a;->g(Landroid/app/Notification$Builder;Z)Landroid/app/Notification$Builder;

    .line 267
    .line 268
    .line 269
    iget-object v0, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 270
    .line 271
    iget-object v1, p1, Landroidx/core/app/k$e;->x:Ljava/lang/String;

    .line 272
    .line 273
    invoke-static {v0, v1}, Landroidx/core/app/l$a;->e(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 274
    .line 275
    .line 276
    iget-object v0, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 277
    .line 278
    iget-object v1, p1, Landroidx/core/app/k$e;->z:Ljava/lang/String;

    .line 279
    .line 280
    invoke-static {v0, v1}, Landroidx/core/app/l$a;->h(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 281
    .line 282
    .line 283
    iget-object v0, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 284
    .line 285
    iget-boolean v1, p1, Landroidx/core/app/k$e;->y:Z

    .line 286
    .line 287
    invoke-static {v0, v1}, Landroidx/core/app/l$a;->f(Landroid/app/Notification$Builder;Z)Landroid/app/Notification$Builder;

    .line 288
    .line 289
    .line 290
    iget v0, p1, Landroidx/core/app/k$e;->P:I

    .line 291
    .line 292
    iput v0, p0, Landroidx/core/app/l;->h:I

    .line 293
    .line 294
    iget-object v0, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 295
    .line 296
    iget-object v1, p1, Landroidx/core/app/k$e;->D:Ljava/lang/String;

    .line 297
    .line 298
    invoke-static {v0, v1}, Landroidx/core/app/l$b;->b(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 299
    .line 300
    .line 301
    iget-object v0, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 302
    .line 303
    iget v1, p1, Landroidx/core/app/k$e;->F:I

    .line 304
    .line 305
    invoke-static {v0, v1}, Landroidx/core/app/l$b;->c(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    .line 306
    .line 307
    .line 308
    iget-object v0, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 309
    .line 310
    iget v1, p1, Landroidx/core/app/k$e;->G:I

    .line 311
    .line 312
    invoke-static {v0, v1}, Landroidx/core/app/l$b;->f(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    .line 313
    .line 314
    .line 315
    iget-object v0, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 316
    .line 317
    iget-object v1, p1, Landroidx/core/app/k$e;->H:Landroid/app/Notification;

    .line 318
    .line 319
    invoke-static {v0, v1}, Landroidx/core/app/l$b;->d(Landroid/app/Notification$Builder;Landroid/app/Notification;)Landroid/app/Notification$Builder;

    .line 320
    .line 321
    .line 322
    iget-object v0, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 323
    .line 324
    iget-object v1, v2, Landroid/app/Notification;->sound:Landroid/net/Uri;

    .line 325
    .line 326
    iget-object v3, v2, Landroid/app/Notification;->audioAttributes:Landroid/media/AudioAttributes;

    .line 327
    .line 328
    invoke-static {v0, v1, v3}, Landroidx/core/app/l$b;->e(Landroid/app/Notification$Builder;Landroid/net/Uri;Ljava/lang/Object;)Landroid/app/Notification$Builder;

    .line 329
    .line 330
    .line 331
    iget-object v0, p1, Landroidx/core/app/k$e;->V:Ljava/util/ArrayList;

    .line 332
    .line 333
    if-eqz v0, :cond_7

    .line 334
    .line 335
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 336
    .line 337
    .line 338
    move-result v1

    .line 339
    if-nez v1, :cond_7

    .line 340
    .line 341
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 346
    .line 347
    .line 348
    move-result v1

    .line 349
    if-eqz v1, :cond_7

    .line 350
    .line 351
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v1

    .line 355
    check-cast v1, Ljava/lang/String;

    .line 356
    .line 357
    iget-object v3, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 358
    .line 359
    invoke-static {v3, v1}, Landroidx/core/app/l$b;->a(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 360
    .line 361
    .line 362
    goto :goto_6

    .line 363
    :cond_7
    iget-object v0, p1, Landroidx/core/app/k$e;->K:Landroid/widget/RemoteViews;

    .line 364
    .line 365
    iput-object v0, p0, Landroidx/core/app/l;->i:Landroid/widget/RemoteViews;

    .line 366
    .line 367
    iget-object v0, p1, Landroidx/core/app/k$e;->d:Ljava/util/ArrayList;

    .line 368
    .line 369
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 370
    .line 371
    .line 372
    move-result v0

    .line 373
    if-lez v0, :cond_a

    .line 374
    .line 375
    invoke-virtual {p1}, Landroidx/core/app/k$e;->c()Landroid/os/Bundle;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    const-string v1, "android.car.EXTENSIONS"

    .line 380
    .line 381
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    if-nez v0, :cond_8

    .line 386
    .line 387
    new-instance v0, Landroid/os/Bundle;

    .line 388
    .line 389
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 390
    .line 391
    .line 392
    :cond_8
    new-instance v3, Landroid/os/Bundle;

    .line 393
    .line 394
    invoke-direct {v3, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 395
    .line 396
    .line 397
    new-instance v8, Landroid/os/Bundle;

    .line 398
    .line 399
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 400
    .line 401
    .line 402
    move v9, v7

    .line 403
    :goto_7
    iget-object v10, p1, Landroidx/core/app/k$e;->d:Ljava/util/ArrayList;

    .line 404
    .line 405
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 406
    .line 407
    .line 408
    move-result v10

    .line 409
    if-ge v9, v10, :cond_9

    .line 410
    .line 411
    invoke-static {v9}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v10

    .line 415
    iget-object v11, p1, Landroidx/core/app/k$e;->d:Ljava/util/ArrayList;

    .line 416
    .line 417
    invoke-virtual {v11, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v11

    .line 421
    check-cast v11, Landroidx/core/app/k$a;

    .line 422
    .line 423
    invoke-static {v11}, Landroidx/core/app/m;->a(Landroidx/core/app/k$a;)Landroid/os/Bundle;

    .line 424
    .line 425
    .line 426
    move-result-object v11

    .line 427
    invoke-virtual {v8, v10, v11}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 428
    .line 429
    .line 430
    add-int/lit8 v9, v9, 0x1

    .line 431
    .line 432
    goto :goto_7

    .line 433
    :cond_9
    const-string v9, "invisible_actions"

    .line 434
    .line 435
    invoke-virtual {v0, v9, v8}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 436
    .line 437
    .line 438
    invoke-virtual {v3, v9, v8}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {p1}, Landroidx/core/app/k$e;->c()Landroid/os/Bundle;

    .line 442
    .line 443
    .line 444
    move-result-object v8

    .line 445
    invoke-virtual {v8, v1, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 446
    .line 447
    .line 448
    iget-object v0, p0, Landroidx/core/app/l;->g:Landroid/os/Bundle;

    .line 449
    .line 450
    invoke-virtual {v0, v1, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 451
    .line 452
    .line 453
    :cond_a
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 454
    .line 455
    iget-object v1, p1, Landroidx/core/app/k$e;->U:Ljava/lang/Object;

    .line 456
    .line 457
    if-eqz v1, :cond_b

    .line 458
    .line 459
    iget-object v3, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 460
    .line 461
    invoke-static {v3, v1}, Landroidx/core/app/l$c;->c(Landroid/app/Notification$Builder;Ljava/lang/Object;)Landroid/app/Notification$Builder;

    .line 462
    .line 463
    .line 464
    :cond_b
    iget-object v1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 465
    .line 466
    iget-object v3, p1, Landroidx/core/app/k$e;->E:Landroid/os/Bundle;

    .line 467
    .line 468
    invoke-virtual {v1, v3}, Landroid/app/Notification$Builder;->setExtras(Landroid/os/Bundle;)Landroid/app/Notification$Builder;

    .line 469
    .line 470
    .line 471
    iget-object v1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 472
    .line 473
    iget-object v3, p1, Landroidx/core/app/k$e;->t:[Ljava/lang/CharSequence;

    .line 474
    .line 475
    invoke-static {v1, v3}, Landroidx/core/app/l$d;->e(Landroid/app/Notification$Builder;[Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 476
    .line 477
    .line 478
    iget-object v1, p1, Landroidx/core/app/k$e;->I:Landroid/widget/RemoteViews;

    .line 479
    .line 480
    if-eqz v1, :cond_c

    .line 481
    .line 482
    iget-object v3, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 483
    .line 484
    invoke-static {v3, v1}, Landroidx/core/app/l$d;->c(Landroid/app/Notification$Builder;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 485
    .line 486
    .line 487
    :cond_c
    iget-object v1, p1, Landroidx/core/app/k$e;->J:Landroid/widget/RemoteViews;

    .line 488
    .line 489
    if-eqz v1, :cond_d

    .line 490
    .line 491
    iget-object v3, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 492
    .line 493
    invoke-static {v3, v1}, Landroidx/core/app/l$d;->b(Landroid/app/Notification$Builder;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 494
    .line 495
    .line 496
    :cond_d
    iget-object v1, p1, Landroidx/core/app/k$e;->K:Landroid/widget/RemoteViews;

    .line 497
    .line 498
    if-eqz v1, :cond_e

    .line 499
    .line 500
    iget-object v3, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 501
    .line 502
    invoke-static {v3, v1}, Landroidx/core/app/l$d;->d(Landroid/app/Notification$Builder;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 503
    .line 504
    .line 505
    :cond_e
    iget-object v1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 506
    .line 507
    iget v3, p1, Landroidx/core/app/k$e;->M:I

    .line 508
    .line 509
    invoke-static {v1, v3}, Landroidx/core/app/l$e;->b(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    .line 510
    .line 511
    .line 512
    iget-object v1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 513
    .line 514
    iget-object v3, p1, Landroidx/core/app/k$e;->s:Ljava/lang/CharSequence;

    .line 515
    .line 516
    invoke-static {v1, v3}, Landroidx/core/app/l$e;->e(Landroid/app/Notification$Builder;Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 517
    .line 518
    .line 519
    iget-object v1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 520
    .line 521
    iget-object v3, p1, Landroidx/core/app/k$e;->N:Ljava/lang/String;

    .line 522
    .line 523
    invoke-static {v1, v3}, Landroidx/core/app/l$e;->f(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 524
    .line 525
    .line 526
    iget-object v1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 527
    .line 528
    iget-wide v8, p1, Landroidx/core/app/k$e;->O:J

    .line 529
    .line 530
    invoke-static {v1, v8, v9}, Landroidx/core/app/l$e;->g(Landroid/app/Notification$Builder;J)Landroid/app/Notification$Builder;

    .line 531
    .line 532
    .line 533
    iget-object v1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 534
    .line 535
    iget v3, p1, Landroidx/core/app/k$e;->P:I

    .line 536
    .line 537
    invoke-static {v1, v3}, Landroidx/core/app/l$e;->d(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    .line 538
    .line 539
    .line 540
    iget-boolean v1, p1, Landroidx/core/app/k$e;->C:Z

    .line 541
    .line 542
    if-eqz v1, :cond_f

    .line 543
    .line 544
    iget-object v1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 545
    .line 546
    iget-boolean v3, p1, Landroidx/core/app/k$e;->B:Z

    .line 547
    .line 548
    invoke-static {v1, v3}, Landroidx/core/app/l$e;->c(Landroid/app/Notification$Builder;Z)Landroid/app/Notification$Builder;

    .line 549
    .line 550
    .line 551
    :cond_f
    iget-object v1, p1, Landroidx/core/app/k$e;->L:Ljava/lang/String;

    .line 552
    .line 553
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 554
    .line 555
    .line 556
    move-result v1

    .line 557
    if-nez v1, :cond_10

    .line 558
    .line 559
    iget-object v1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 560
    .line 561
    invoke-virtual {v1, v4}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;)Landroid/app/Notification$Builder;

    .line 562
    .line 563
    .line 564
    move-result-object v1

    .line 565
    invoke-virtual {v1, v7}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    .line 566
    .line 567
    .line 568
    move-result-object v1

    .line 569
    invoke-virtual {v1, v7, v7, v7}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    .line 570
    .line 571
    .line 572
    move-result-object v1

    .line 573
    invoke-virtual {v1, v4}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    .line 574
    .line 575
    .line 576
    :cond_10
    iget-object v1, p1, Landroidx/core/app/k$e;->c:Ljava/util/ArrayList;

    .line 577
    .line 578
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 579
    .line 580
    .line 581
    move-result-object v1

    .line 582
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 583
    .line 584
    .line 585
    move-result v3

    .line 586
    if-nez v3, :cond_16

    .line 587
    .line 588
    iget-object v1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 589
    .line 590
    iget-boolean v3, p1, Landroidx/core/app/k$e;->R:Z

    .line 591
    .line 592
    invoke-static {v1, v3}, Landroidx/core/app/l$g;->a(Landroid/app/Notification$Builder;Z)Landroid/app/Notification$Builder;

    .line 593
    .line 594
    .line 595
    iget-object v1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 596
    .line 597
    invoke-static {v4}, Landroidx/core/app/k$d;->a(Landroidx/core/app/k$d;)Landroid/app/Notification$BubbleMetadata;

    .line 598
    .line 599
    .line 600
    move-result-object v3

    .line 601
    invoke-static {v1, v3}, Landroidx/core/app/l$g;->b(Landroid/app/Notification$Builder;Landroid/app/Notification$BubbleMetadata;)Landroid/app/Notification$Builder;

    .line 602
    .line 603
    .line 604
    const/16 v1, 0x1f

    .line 605
    .line 606
    if-lt v0, v1, :cond_11

    .line 607
    .line 608
    iget v1, p1, Landroidx/core/app/k$e;->Q:I

    .line 609
    .line 610
    if-eqz v1, :cond_11

    .line 611
    .line 612
    iget-object v3, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 613
    .line 614
    invoke-static {v3, v1}, Landroidx/core/app/l$h;->b(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    .line 615
    .line 616
    .line 617
    :cond_11
    const/16 v1, 0x24

    .line 618
    .line 619
    if-lt v0, v1, :cond_12

    .line 620
    .line 621
    iget-object v0, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 622
    .line 623
    iget-object v1, p1, Landroidx/core/app/k$e;->g:Ljava/lang/String;

    .line 624
    .line 625
    invoke-static {v0, v1}, Landroidx/core/app/l$i;->a(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 626
    .line 627
    .line 628
    :cond_12
    iget-boolean p1, p1, Landroidx/core/app/k$e;->T:Z

    .line 629
    .line 630
    if-eqz p1, :cond_15

    .line 631
    .line 632
    iget-object p1, p0, Landroidx/core/app/l;->c:Landroidx/core/app/k$e;

    .line 633
    .line 634
    iget-boolean p1, p1, Landroidx/core/app/k$e;->y:Z

    .line 635
    .line 636
    if-eqz p1, :cond_13

    .line 637
    .line 638
    iput v5, p0, Landroidx/core/app/l;->h:I

    .line 639
    .line 640
    goto :goto_8

    .line 641
    :cond_13
    iput v6, p0, Landroidx/core/app/l;->h:I

    .line 642
    .line 643
    :goto_8
    iget-object p1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 644
    .line 645
    invoke-virtual {p1, v4}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    .line 646
    .line 647
    .line 648
    iget-object p1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 649
    .line 650
    invoke-virtual {p1, v4}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;)Landroid/app/Notification$Builder;

    .line 651
    .line 652
    .line 653
    iget p1, v2, Landroid/app/Notification;->defaults:I

    .line 654
    .line 655
    and-int/lit8 p1, p1, -0x4

    .line 656
    .line 657
    iput p1, v2, Landroid/app/Notification;->defaults:I

    .line 658
    .line 659
    iget-object v0, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 660
    .line 661
    invoke-virtual {v0, p1}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    .line 662
    .line 663
    .line 664
    iget-object p1, p0, Landroidx/core/app/l;->c:Landroidx/core/app/k$e;

    .line 665
    .line 666
    iget-object p1, p1, Landroidx/core/app/k$e;->x:Ljava/lang/String;

    .line 667
    .line 668
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 669
    .line 670
    .line 671
    move-result p1

    .line 672
    if-eqz p1, :cond_14

    .line 673
    .line 674
    iget-object p1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 675
    .line 676
    const-string v0, "silent"

    .line 677
    .line 678
    invoke-static {p1, v0}, Landroidx/core/app/l$a;->e(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 679
    .line 680
    .line 681
    :cond_14
    iget-object p1, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 682
    .line 683
    iget p0, p0, Landroidx/core/app/l;->h:I

    .line 684
    .line 685
    invoke-static {p1, p0}, Landroidx/core/app/l$e;->d(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    .line 686
    .line 687
    .line 688
    :cond_15
    return-void

    .line 689
    :cond_16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 690
    .line 691
    .line 692
    move-result-object p0

    .line 693
    invoke-static {p0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 694
    .line 695
    .line 696
    throw v4
.end method

.method private b(Landroidx/core/app/k$a;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroidx/core/app/k$a;->d()Landroidx/core/graphics/drawable/IconCompat;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/core/graphics/drawable/IconCompat;->l()Landroid/graphics/drawable/Icon;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-virtual {p1}, Landroidx/core/app/k$a;->h()Ljava/lang/CharSequence;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p1}, Landroidx/core/app/k$a;->a()Landroid/app/PendingIntent;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v0, v1, v2}, Landroidx/core/app/l$c;->a(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)Landroid/app/Notification$Action$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1}, Landroidx/core/app/k$a;->e()[Landroidx/core/app/s;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Landroidx/core/app/k$a;->e()[Landroidx/core/app/s;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v1}, Landroidx/core/app/s;->b([Landroidx/core/app/s;)[Landroid/app/RemoteInput;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    array-length v2, v1

    .line 40
    const/4 v3, 0x0

    .line 41
    :goto_1
    if-ge v3, v2, :cond_1

    .line 42
    .line 43
    aget-object v4, v1, v3

    .line 44
    .line 45
    invoke-static {v0, v4}, Landroidx/core/app/l$a;->c(Landroid/app/Notification$Action$Builder;Landroid/app/RemoteInput;)Landroid/app/Notification$Action$Builder;

    .line 46
    .line 47
    .line 48
    add-int/lit8 v3, v3, 0x1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    invoke-virtual {p1}, Landroidx/core/app/k$a;->c()Landroid/os/Bundle;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    new-instance v1, Landroid/os/Bundle;

    .line 58
    .line 59
    invoke-virtual {p1}, Landroidx/core/app/k$a;->c()Landroid/os/Bundle;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-direct {v1, v2}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_2
    new-instance v1, Landroid/os/Bundle;

    .line 68
    .line 69
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 70
    .line 71
    .line 72
    :goto_2
    const-string v2, "android.support.allowGeneratedReplies"

    .line 73
    .line 74
    invoke-virtual {p1}, Landroidx/core/app/k$a;->b()Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 79
    .line 80
    .line 81
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 82
    .line 83
    invoke-virtual {p1}, Landroidx/core/app/k$a;->b()Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    invoke-static {v0, v3}, Landroidx/core/app/l$d;->a(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    .line 88
    .line 89
    .line 90
    const-string v3, "android.support.action.semanticAction"

    .line 91
    .line 92
    invoke-virtual {p1}, Landroidx/core/app/k$a;->f()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    invoke-virtual {v1, v3, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1}, Landroidx/core/app/k$a;->f()I

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    invoke-static {v0, v3}, Landroidx/core/app/l$f;->a(Landroid/app/Notification$Action$Builder;I)Landroid/app/Notification$Action$Builder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Landroidx/core/app/k$a;->j()Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    invoke-static {v0, v3}, Landroidx/core/app/l$g;->c(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    .line 111
    .line 112
    .line 113
    const/16 v3, 0x1f

    .line 114
    .line 115
    if-lt v2, v3, :cond_3

    .line 116
    .line 117
    invoke-virtual {p1}, Landroidx/core/app/k$a;->i()Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    invoke-static {v0, v2}, Landroidx/core/app/l$h;->a(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    .line 122
    .line 123
    .line 124
    :cond_3
    const-string v2, "android.support.action.showsUserInterface"

    .line 125
    .line 126
    invoke-virtual {p1}, Landroidx/core/app/k$a;->g()Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 131
    .line 132
    .line 133
    invoke-static {v0, v1}, Landroidx/core/app/l$a;->b(Landroid/app/Notification$Action$Builder;Landroid/os/Bundle;)Landroid/app/Notification$Action$Builder;

    .line 134
    .line 135
    .line 136
    iget-object p0, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 137
    .line 138
    invoke-static {v0}, Landroidx/core/app/l$a;->d(Landroid/app/Notification$Action$Builder;)Landroid/app/Notification$Action;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-static {p0, p1}, Landroidx/core/app/l$a;->a(Landroid/app/Notification$Builder;Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 143
    .line 144
    .line 145
    return-void
.end method


# virtual methods
.method public a()Landroid/app/Notification$Builder;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Landroid/app/Notification;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/core/app/l;->c:Landroidx/core/app/k$e;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/core/app/k$e;->q:Landroidx/core/app/k$f;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Landroidx/core/app/k$f;->b(Landroidx/core/app/i;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Landroidx/core/app/k$f;->e(Landroidx/core/app/i;)Landroid/widget/RemoteViews;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v1, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Landroidx/core/app/l;->d()Landroid/app/Notification;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    iput-object v1, v2, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    iget-object v1, p0, Landroidx/core/app/l;->c:Landroidx/core/app/k$e;

    .line 28
    .line 29
    iget-object v1, v1, Landroidx/core/app/k$e;->I:Landroid/widget/RemoteViews;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    iput-object v1, v2, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 34
    .line 35
    :cond_3
    :goto_1
    if-eqz v0, :cond_4

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Landroidx/core/app/k$f;->d(Landroidx/core/app/i;)Landroid/widget/RemoteViews;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-eqz v1, :cond_4

    .line 42
    .line 43
    iput-object v1, v2, Landroid/app/Notification;->bigContentView:Landroid/widget/RemoteViews;

    .line 44
    .line 45
    :cond_4
    if-eqz v0, :cond_5

    .line 46
    .line 47
    iget-object v1, p0, Landroidx/core/app/l;->c:Landroidx/core/app/k$e;

    .line 48
    .line 49
    iget-object v1, v1, Landroidx/core/app/k$e;->q:Landroidx/core/app/k$f;

    .line 50
    .line 51
    invoke-virtual {v1, p0}, Landroidx/core/app/k$f;->f(Landroidx/core/app/i;)Landroid/widget/RemoteViews;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-eqz p0, :cond_5

    .line 56
    .line 57
    iput-object p0, v2, Landroid/app/Notification;->headsUpContentView:Landroid/widget/RemoteViews;

    .line 58
    .line 59
    :cond_5
    if-eqz v0, :cond_6

    .line 60
    .line 61
    invoke-static {v2}, Landroidx/core/app/k;->a(Landroid/app/Notification;)Landroid/os/Bundle;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-eqz p0, :cond_6

    .line 66
    .line 67
    invoke-virtual {v0, p0}, Landroidx/core/app/k$f;->a(Landroid/os/Bundle;)V

    .line 68
    .line 69
    .line 70
    :cond_6
    return-object v2
.end method

.method protected d()Landroid/app/Notification;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/core/app/l;->b:Landroid/app/Notification$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method e()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/core/app/l;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method
