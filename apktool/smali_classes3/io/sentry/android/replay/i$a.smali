.class public final Lio/sentry/android/replay/i$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/android/replay/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/android/replay/i$a;-><init>()V

    return-void
.end method

.method public static synthetic a(Lio/sentry/android/replay/i;Ljava/io/File;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lio/sentry/android/replay/i$a;->b(Lio/sentry/android/replay/i;Ljava/io/File;Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final b(Lio/sentry/android/replay/i;Ljava/io/File;Ljava/lang/String;)Z
    .locals 11

    .line 1
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    const/4 v1, 0x0

    .line 6
    const-string v2, ".jpg"

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-static {p2, v2, v3, v0, v1}, Lkotlin/text/StringsKt;->v(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    new-instance v5, Ljava/io/File;

    .line 16
    .line 17
    invoke-direct {v5, p1, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v5}, Lu8/i;->u(Ljava/io/File;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, Lkotlin/text/StringsKt;->o(Ljava/lang/String;)Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 31
    .line 32
    .line 33
    move-result-wide v6

    .line 34
    const/4 v9, 0x4

    .line 35
    const/4 v10, 0x0

    .line 36
    const/4 v8, 0x0

    .line 37
    move-object v4, p0

    .line 38
    invoke-static/range {v4 .. v10}, Lio/sentry/android/replay/i;->j(Lio/sentry/android/replay/i;Ljava/io/File;JLjava/lang/String;ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return v3
.end method


# virtual methods
.method public final c(Lio/sentry/w3;Lio/sentry/protocol/x;Lkotlin/jvm/functions/Function1;)Lio/sentry/android/replay/d;
    .locals 25

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    const-string v3, ""

    const-string v4, "options"

    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "replayId"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual/range {p0 .. p2}, Lio/sentry/android/replay/i$a;->d(Lio/sentry/w3;Lio/sentry/protocol/x;)Ljava/io/File;

    move-result-object v4

    .line 2
    new-instance v5, Ljava/io/File;

    const-string v6, ".ongoing_segment"

    invoke-direct {v5, v4, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 3
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    move-result v6

    const/4 v7, 0x0

    if-nez v6, :cond_0

    .line 4
    invoke-virtual {v0}, Lio/sentry/w3;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/f3;->DEBUG:Lio/sentry/f3;

    const-string v3, "No ongoing segment found for replay: %s"

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 5
    invoke-static {v4}, Lio/sentry/util/i;->a(Ljava/io/File;)Z

    return-object v7

    .line 6
    :cond_0
    new-instance v6, Ljava/util/LinkedHashMap;

    invoke-direct {v6}, Ljava/util/LinkedHashMap;-><init>()V

    .line 7
    sget-object v8, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 8
    new-instance v9, Ljava/io/InputStreamReader;

    new-instance v10, Ljava/io/FileInputStream;

    invoke-direct {v10, v5}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    invoke-direct {v9, v10, v8}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    new-instance v5, Ljava/io/BufferedReader;

    const/16 v8, 0x2000

    invoke-direct {v5, v9, v8}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V

    :try_start_0
    invoke-static {v5}, Lu8/r;->e(Ljava/io/BufferedReader;)Lkotlin/sequences/Sequence;

    move-result-object v8

    .line 9
    invoke-interface {v8}, Lkotlin/sequences/Sequence;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    const/4 v10, 0x1

    const/4 v11, 0x0

    if-eqz v9, :cond_1

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .line 10
    move-object v12, v9

    check-cast v12, Ljava/lang/String;

    .line 11
    const-string v9, "="

    filled-new-array {v9}, [Ljava/lang/String;

    move-result-object v13

    const/16 v16, 0x2

    const/16 v17, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x2

    invoke-static/range {v12 .. v17}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    move-result-object v9

    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 12
    invoke-static {v11, v9}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v9

    .line 13
    invoke-virtual {v9}, Lkotlin/Pair;->c()Ljava/lang/Object;

    move-result-object v10

    invoke-virtual {v9}, Lkotlin/Pair;->d()Ljava/lang/Object;

    move-result-object v9

    invoke-interface {v6, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object v1, v0

    goto/16 :goto_f

    .line 14
    :cond_1
    invoke-static {v5, v7}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 15
    const-string v5, "config.height"

    invoke-virtual {v6, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    if-eqz v5, :cond_2

    invoke-static {v5}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v5

    goto :goto_1

    :cond_2
    move-object v5, v7

    .line 16
    :goto_1
    const-string v8, "config.width"

    invoke-virtual {v6, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    if-eqz v8, :cond_3

    invoke-static {v8}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v8

    goto :goto_2

    :cond_3
    move-object v8, v7

    .line 17
    :goto_2
    const-string v9, "config.frame-rate"

    invoke-virtual {v6, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    if-eqz v9, :cond_4

    invoke-static {v9}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v9

    goto :goto_3

    :cond_4
    move-object v9, v7

    .line 18
    :goto_3
    const-string v12, "config.bit-rate"

    invoke-virtual {v6, v12}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    if-eqz v12, :cond_5

    invoke-static {v12}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v12

    goto :goto_4

    :cond_5
    move-object v12, v7

    .line 19
    :goto_4
    const-string v13, "segment.id"

    invoke-virtual {v6, v13}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    if-eqz v13, :cond_6

    invoke-static {v13}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v13

    goto :goto_5

    :cond_6
    move-object v13, v7

    .line 20
    :goto_5
    :try_start_1
    const-string v14, "segment.timestamp"

    invoke-virtual {v6, v14}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    if-nez v14, :cond_7

    move-object v14, v3

    :cond_7
    invoke-static {v14}, Lio/sentry/l;->f(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v14
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_6

    :catchall_1
    move-object v14, v7

    .line 21
    :goto_6
    :try_start_2
    const-string v15, "replay.type"

    invoke-virtual {v6, v15}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/String;

    if-nez v15, :cond_8

    goto :goto_7

    :cond_8
    move-object v3, v15

    :goto_7
    invoke-static {v3}, Lio/sentry/x3$b;->valueOf(Ljava/lang/String;)Lio/sentry/x3$b;

    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_8

    :catchall_2
    move-object v3, v7

    :goto_8
    if-eqz v5, :cond_14

    if-eqz v8, :cond_14

    if-eqz v9, :cond_14

    if-eqz v12, :cond_14

    if-eqz v13, :cond_14

    const/4 v15, -0x1

    move-object/from16 p0, v7

    .line 22
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v7

    if-eq v7, v15, :cond_15

    if-eqz v14, :cond_15

    if-nez v3, :cond_9

    goto/16 :goto_e

    .line 23
    :cond_9
    new-instance v16, Lio/sentry/android/replay/s;

    .line 24
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v17

    .line 25
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v18

    .line 26
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v21

    .line 27
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    move-result v22

    const/high16 v19, 0x3f800000    # 1.0f

    const/high16 v20, 0x3f800000    # 1.0f

    .line 28
    invoke-direct/range {v16 .. v22}, Lio/sentry/android/replay/s;-><init>(IIFFII)V

    if-eqz v2, :cond_a

    .line 29
    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/android/replay/i;

    if-nez v2, :cond_b

    :cond_a
    new-instance v2, Lio/sentry/android/replay/i;

    invoke-direct {v2, v0, v1}, Lio/sentry/android/replay/i;-><init>(Lio/sentry/w3;Lio/sentry/protocol/x;)V

    .line 30
    :cond_b
    invoke-virtual {v2}, Lio/sentry/android/replay/i;->C0()Ljava/io/File;

    move-result-object v5

    if-eqz v5, :cond_c

    new-instance v7, Lio/sentry/android/replay/h;

    invoke-direct {v7, v2}, Lio/sentry/android/replay/h;-><init>(Lio/sentry/android/replay/i;)V

    invoke-virtual {v5, v7}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 31
    :cond_c
    invoke-virtual {v2}, Lio/sentry/android/replay/i;->U()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_d

    .line 32
    invoke-virtual {v0}, Lio/sentry/w3;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/f3;->DEBUG:Lio/sentry/f3;

    const-string v3, "No frames found for replay: %s, deleting the replay"

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 33
    invoke-static {v4}, Lio/sentry/util/i;->a(Ljava/io/File;)Z

    return-object p0

    .line 34
    :cond_d
    invoke-virtual {v2}, Lio/sentry/android/replay/i;->U()Ljava/util/List;

    move-result-object v1

    .line 35
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    if-le v4, v10, :cond_e

    new-instance v4, Lio/sentry/android/replay/i$a$a;

    invoke-direct {v4}, Lio/sentry/android/replay/i$a$a;-><init>()V

    invoke-static {v1, v4}, Lkotlin/collections/CollectionsKt;->B(Ljava/util/List;Ljava/util/Comparator;)V

    .line 36
    :cond_e
    sget-object v1, Lio/sentry/x3$b;->SESSION:Lio/sentry/x3$b;

    if-ne v3, v1, :cond_f

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v11

    :cond_f
    move/from16 v19, v11

    if-ne v3, v1, :cond_10

    :goto_9
    move-object/from16 v18, v14

    goto :goto_a

    .line 37
    :cond_10
    invoke-virtual {v2}, Lio/sentry/android/replay/i;->U()Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->j0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/android/replay/j;

    invoke-virtual {v1}, Lio/sentry/android/replay/j;->c()J

    move-result-wide v4

    invoke-static {v4, v5}, Lio/sentry/l;->e(J)Ljava/util/Date;

    move-result-object v14

    .line 38
    invoke-static {v14}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    goto :goto_9

    .line 39
    :goto_a
    invoke-virtual {v2}, Lio/sentry/android/replay/i;->U()Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->u0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/android/replay/j;

    invoke-virtual {v1}, Lio/sentry/android/replay/j;->c()J

    move-result-wide v4

    invoke-virtual/range {v18 .. v18}, Ljava/util/Date;->getTime()J

    move-result-wide v7

    sub-long/2addr v4, v7

    const/16 v1, 0x3e8

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v7

    div-int/2addr v1, v7

    int-to-long v7, v1

    add-long v20, v4, v7

    .line 40
    const-string v1, "replay.recording"

    invoke-virtual {v6, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_13

    .line 41
    new-instance v4, Ljava/io/StringReader;

    invoke-direct {v4, v1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 42
    invoke-virtual {v0}, Lio/sentry/w3;->getSerializer()Lio/sentry/f0;

    move-result-object v0

    const-class v1, Lio/sentry/A1;

    invoke-interface {v0, v4, v1}, Lio/sentry/f0;->c(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/A1;

    if-eqz v0, :cond_11

    .line 43
    invoke-virtual {v0}, Lio/sentry/A1;->a()Ljava/util/List;

    move-result-object v1

    goto :goto_b

    :cond_11
    move-object/from16 v1, p0

    :goto_b
    if-eqz v1, :cond_12

    .line 44
    new-instance v7, Ljava/util/LinkedList;

    invoke-virtual {v0}, Lio/sentry/A1;->a()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    invoke-direct {v7, v0}, Ljava/util/LinkedList;-><init>(Ljava/util/Collection;)V

    goto :goto_c

    :cond_12
    move-object/from16 v7, p0

    :goto_c
    if-eqz v7, :cond_13

    goto :goto_d

    .line 45
    :cond_13
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    move-result-object v7

    .line 46
    :goto_d
    new-instance v15, Lio/sentry/android/replay/d;

    .line 47
    const-string v0, "replay.screen-at-start"

    invoke-virtual {v6, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v23, v0

    check-cast v23, Ljava/lang/String;

    .line 48
    new-instance v0, Lio/sentry/android/replay/i$a$b;

    invoke-direct {v0}, Lio/sentry/android/replay/i$a$b;-><init>()V

    invoke-static {v7, v0}, Lkotlin/collections/CollectionsKt;->K0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v24

    move-object/from16 v17, v2

    move-object/from16 v22, v3

    .line 49
    invoke-direct/range {v15 .. v24}, Lio/sentry/android/replay/d;-><init>(Lio/sentry/android/replay/s;Lio/sentry/android/replay/i;Ljava/util/Date;IJLio/sentry/x3$b;Ljava/lang/String;Ljava/util/List;)V

    return-object v15

    :cond_14
    move-object/from16 p0, v7

    .line 50
    :cond_15
    :goto_e
    invoke-virtual {v0}, Lio/sentry/w3;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    .line 51
    sget-object v2, Lio/sentry/f3;->DEBUG:Lio/sentry/f3;

    .line 52
    const-string v3, "Incorrect segment values found for replay: %s, deleting the replay"

    .line 53
    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    .line 54
    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 55
    invoke-static {v4}, Lio/sentry/util/i;->a(Ljava/io/File;)Z

    return-object p0

    .line 56
    :goto_f
    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    :catchall_3
    move-exception v0

    invoke-static {v5, v1}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public final d(Lio/sentry/w3;Lio/sentry/protocol/x;)Ljava/io/File;
    .locals 2

    .line 1
    const-string p0, "options"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "replayId"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lio/sentry/w3;->getCacheDirPath()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p0, Ljava/io/File;

    .line 25
    .line 26
    invoke-virtual {p1}, Lio/sentry/w3;->getCacheDirPath()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v1, "replay_"

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-direct {p0, p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Ljava/io/File;->mkdirs()Z

    .line 54
    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lio/sentry/w3;->getLogger()Lio/sentry/ILogger;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    sget-object p1, Lio/sentry/f3;->WARNING:Lio/sentry/f3;

    .line 62
    .line 63
    const/4 p2, 0x0

    .line 64
    new-array p2, p2, [Ljava/lang/Object;

    .line 65
    .line 66
    const-string v0, "SentryOptions.cacheDirPath is not set, session replay is no-op"

    .line 67
    .line 68
    invoke-interface {p0, p1, v0, p2}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    const/4 p0, 0x0

    .line 72
    return-object p0
.end method
