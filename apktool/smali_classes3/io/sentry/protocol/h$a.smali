.class public final Lio/sentry/protocol/h$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/r0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/protocol/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lio/sentry/j1;Lio/sentry/ILogger;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/sentry/protocol/h$a;->b(Lio/sentry/j1;Lio/sentry/ILogger;)Lio/sentry/protocol/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public b(Lio/sentry/j1;Lio/sentry/ILogger;)Lio/sentry/protocol/h;
    .locals 9

    .line 1
    invoke-interface {p1}, Lio/sentry/j1;->u()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, v0

    .line 7
    move-object v2, v1

    .line 8
    move-object v3, v2

    .line 9
    move-object v4, v3

    .line 10
    move-object v5, v4

    .line 11
    :goto_0
    invoke-interface {p1}, Lio/sentry/j1;->peek()Lio/sentry/vendor/gson/stream/b;

    .line 12
    .line 13
    .line 14
    move-result-object v6

    .line 15
    sget-object v7, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    .line 16
    .line 17
    if-ne v6, v7, :cond_7

    .line 18
    .line 19
    invoke-interface {p1}, Lio/sentry/j1;->z0()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    const/4 v8, -0x1

    .line 31
    sparse-switch v7, :sswitch_data_0

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :sswitch_0
    const-string v7, "message"

    .line 36
    .line 37
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    if-nez v7, :cond_0

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    const/4 v8, 0x5

    .line 45
    goto :goto_1

    .line 46
    :sswitch_1
    const-string v7, "contact_email"

    .line 47
    .line 48
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    if-nez v7, :cond_1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    const/4 v8, 0x4

    .line 56
    goto :goto_1

    .line 57
    :sswitch_2
    const-string v7, "name"

    .line 58
    .line 59
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    if-nez v7, :cond_2

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    const/4 v8, 0x3

    .line 67
    goto :goto_1

    .line 68
    :sswitch_3
    const-string v7, "url"

    .line 69
    .line 70
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v7

    .line 74
    if-nez v7, :cond_3

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    const/4 v8, 0x2

    .line 78
    goto :goto_1

    .line 79
    :sswitch_4
    const-string v7, "replay_id"

    .line 80
    .line 81
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    if-nez v7, :cond_4

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_4
    const/4 v8, 0x1

    .line 89
    goto :goto_1

    .line 90
    :sswitch_5
    const-string v7, "associated_event_id"

    .line 91
    .line 92
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    if-nez v7, :cond_5

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_5
    const/4 v8, 0x0

    .line 100
    :goto_1
    packed-switch v8, :pswitch_data_0

    .line 101
    .line 102
    .line 103
    if-nez v5, :cond_6

    .line 104
    .line 105
    new-instance v5, Ljava/util/HashMap;

    .line 106
    .line 107
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 108
    .line 109
    .line 110
    :cond_6
    invoke-interface {p1, p2, v5, v6}, Lio/sentry/j1;->p0(Lio/sentry/ILogger;Ljava/util/Map;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :pswitch_0
    invoke-interface {p1}, Lio/sentry/j1;->f0()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    goto :goto_0

    .line 119
    :pswitch_1
    invoke-interface {p1}, Lio/sentry/j1;->f0()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    goto :goto_0

    .line 124
    :pswitch_2
    invoke-interface {p1}, Lio/sentry/j1;->f0()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    goto :goto_0

    .line 129
    :pswitch_3
    invoke-interface {p1}, Lio/sentry/j1;->f0()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    goto :goto_0

    .line 134
    :pswitch_4
    new-instance v3, Lio/sentry/protocol/x$a;

    .line 135
    .line 136
    invoke-direct {v3}, Lio/sentry/protocol/x$a;-><init>()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v3, p1, p2}, Lio/sentry/protocol/x$a;->b(Lio/sentry/j1;Lio/sentry/ILogger;)Lio/sentry/protocol/x;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    goto/16 :goto_0

    .line 144
    .line 145
    :pswitch_5
    new-instance v2, Lio/sentry/protocol/x$a;

    .line 146
    .line 147
    invoke-direct {v2}, Lio/sentry/protocol/x$a;-><init>()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v2, p1, p2}, Lio/sentry/protocol/x$a;->b(Lio/sentry/j1;Lio/sentry/ILogger;)Lio/sentry/protocol/x;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    goto/16 :goto_0

    .line 155
    .line 156
    :cond_7
    invoke-interface {p1}, Lio/sentry/j1;->q()V

    .line 157
    .line 158
    .line 159
    if-eqz p0, :cond_8

    .line 160
    .line 161
    new-instance p1, Lio/sentry/protocol/h;

    .line 162
    .line 163
    invoke-direct {p1, p0}, Lio/sentry/protocol/h;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-static {p1, v0}, Lio/sentry/protocol/h;->a(Lio/sentry/protocol/h;Ljava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    invoke-static {p1, v1}, Lio/sentry/protocol/h;->b(Lio/sentry/protocol/h;Ljava/lang/String;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    invoke-static {p1, v2}, Lio/sentry/protocol/h;->c(Lio/sentry/protocol/h;Lio/sentry/protocol/x;)Lio/sentry/protocol/x;

    .line 173
    .line 174
    .line 175
    invoke-static {p1, v3}, Lio/sentry/protocol/h;->d(Lio/sentry/protocol/h;Lio/sentry/protocol/x;)Lio/sentry/protocol/x;

    .line 176
    .line 177
    .line 178
    invoke-static {p1, v4}, Lio/sentry/protocol/h;->e(Lio/sentry/protocol/h;Ljava/lang/String;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    invoke-static {p1, v5}, Lio/sentry/protocol/h;->f(Lio/sentry/protocol/h;Ljava/util/Map;)Ljava/util/Map;

    .line 182
    .line 183
    .line 184
    return-object p1

    .line 185
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 186
    .line 187
    const-string p1, "Missing required field \"message\""

    .line 188
    .line 189
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    sget-object v0, Lio/sentry/f3;->ERROR:Lio/sentry/f3;

    .line 193
    .line 194
    invoke-interface {p2, v0, p1, p0}, Lio/sentry/ILogger;->b(Lio/sentry/f3;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 195
    .line 196
    .line 197
    throw p0

    .line 198
    nop

    .line 199
    :sswitch_data_0
    .sparse-switch
        -0x39809c07 -> :sswitch_5
        -0x1b1b338d -> :sswitch_4
        0x1c56f -> :sswitch_3
        0x337a8b -> :sswitch_2
        0x38723abd -> :sswitch_1
        0x38eb0007 -> :sswitch_0
    .end sparse-switch

    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
