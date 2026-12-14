.class Lcom/facebook/imagepipeline/producers/i$a;
.super Lcom/facebook/imagepipeline/producers/t;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/producers/i;->g(Lcom/facebook/imagepipeline/producers/n;LB1/d;Z)Lcom/facebook/imagepipeline/producers/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic c:LB1/d;

.field final synthetic d:Z

.field final synthetic e:Lcom/facebook/imagepipeline/producers/i;


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/producers/i;Lcom/facebook/imagepipeline/producers/n;LB1/d;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/producers/i$a;->e:Lcom/facebook/imagepipeline/producers/i;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/facebook/imagepipeline/producers/i$a;->c:LB1/d;

    .line 4
    .line 5
    iput-boolean p4, p0, Lcom/facebook/imagepipeline/producers/i$a;->d:Z

    .line 6
    .line 7
    invoke-direct {p0, p2}, Lcom/facebook/imagepipeline/producers/t;-><init>(Lcom/facebook/imagepipeline/producers/n;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic h(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, LM1/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/facebook/imagepipeline/producers/i$a;->p(LM1/a;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public p(LM1/a;I)V
    .locals 6

    .line 1
    :try_start_0
    invoke-static {}, LY2/b;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "BitmapMemoryCacheProducer#onNewResultImpl"

    .line 8
    .line 9
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-static {p2}, Lcom/facebook/imagepipeline/producers/c;->d(I)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-nez p1, :cond_2

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/producers/t;->o()Lcom/facebook/imagepipeline/producers/n;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-interface {p0, v1, p2}, Lcom/facebook/imagepipeline/producers/n;->c(Ljava/lang/Object;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-static {}, LY2/b;->d()Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_b

    .line 33
    .line 34
    invoke-static {}, LY2/b;->b()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    :try_start_1
    invoke-virtual {p1}, LM1/a;->B()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, LR2/e;

    .line 43
    .line 44
    invoke-interface {v2}, LR2/e;->D1()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_a

    .line 49
    .line 50
    const/16 v2, 0x8

    .line 51
    .line 52
    invoke-static {p2, v2}, Lcom/facebook/imagepipeline/producers/c;->m(II)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_3

    .line 57
    .line 58
    goto/16 :goto_5

    .line 59
    .line 60
    :cond_3
    if-nez v0, :cond_6

    .line 61
    .line 62
    iget-object v2, p0, Lcom/facebook/imagepipeline/producers/i$a;->e:Lcom/facebook/imagepipeline/producers/i;

    .line 63
    .line 64
    invoke-static {v2}, Lcom/facebook/imagepipeline/producers/i;->c(Lcom/facebook/imagepipeline/producers/i;)LK2/x;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    iget-object v3, p0, Lcom/facebook/imagepipeline/producers/i$a;->c:LB1/d;

    .line 69
    .line 70
    invoke-interface {v2, v3}, LK2/x;->get(Ljava/lang/Object;)LM1/a;

    .line 71
    .line 72
    .line 73
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 74
    if-eqz v2, :cond_6

    .line 75
    .line 76
    :try_start_2
    invoke-virtual {p1}, LM1/a;->B()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    check-cast v3, LR2/e;

    .line 81
    .line 82
    invoke-interface {v3}, LR2/e;->K0()LR2/p;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v2}, LM1/a;->B()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    check-cast v4, LR2/e;

    .line 91
    .line 92
    invoke-interface {v4}, LR2/e;->K0()LR2/p;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-interface {v4}, LR2/p;->a()Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-nez v5, :cond_5

    .line 101
    .line 102
    invoke-interface {v4}, LR2/p;->c()I

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    invoke-interface {v3}, LR2/p;->c()I

    .line 107
    .line 108
    .line 109
    move-result v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 110
    if-lt v4, v3, :cond_4

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_4
    :try_start_3
    invoke-static {v2}, LM1/a;->v(LM1/a;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :catchall_0
    move-exception p0

    .line 118
    goto :goto_1

    .line 119
    :cond_5
    :goto_0
    :try_start_4
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/producers/t;->o()Lcom/facebook/imagepipeline/producers/n;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    invoke-interface {p0, v2, p2}, Lcom/facebook/imagepipeline/producers/n;->c(Ljava/lang/Object;I)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 124
    .line 125
    .line 126
    :try_start_5
    invoke-static {v2}, LM1/a;->v(LM1/a;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 127
    .line 128
    .line 129
    invoke-static {}, LY2/b;->d()Z

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    if-eqz p0, :cond_b

    .line 134
    .line 135
    invoke-static {}, LY2/b;->b()V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :goto_1
    :try_start_6
    invoke-static {v2}, LM1/a;->v(LM1/a;)V

    .line 140
    .line 141
    .line 142
    throw p0

    .line 143
    :cond_6
    :goto_2
    iget-boolean v2, p0, Lcom/facebook/imagepipeline/producers/i$a;->d:Z

    .line 144
    .line 145
    if-eqz v2, :cond_7

    .line 146
    .line 147
    iget-object v1, p0, Lcom/facebook/imagepipeline/producers/i$a;->e:Lcom/facebook/imagepipeline/producers/i;

    .line 148
    .line 149
    invoke-static {v1}, Lcom/facebook/imagepipeline/producers/i;->c(Lcom/facebook/imagepipeline/producers/i;)LK2/x;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    iget-object v2, p0, Lcom/facebook/imagepipeline/producers/i$a;->c:LB1/d;

    .line 154
    .line 155
    invoke-interface {v1, v2, p1}, LK2/x;->e(Ljava/lang/Object;LM1/a;)LM1/a;

    .line 156
    .line 157
    .line 158
    move-result-object v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 159
    :cond_7
    if-eqz v0, :cond_8

    .line 160
    .line 161
    :try_start_7
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/producers/t;->o()Lcom/facebook/imagepipeline/producers/n;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    const/high16 v2, 0x3f800000    # 1.0f

    .line 166
    .line 167
    invoke-interface {v0, v2}, Lcom/facebook/imagepipeline/producers/n;->b(F)V

    .line 168
    .line 169
    .line 170
    goto :goto_3

    .line 171
    :catchall_1
    move-exception p0

    .line 172
    goto :goto_4

    .line 173
    :cond_8
    :goto_3
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/producers/t;->o()Lcom/facebook/imagepipeline/producers/n;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    if-eqz v1, :cond_9

    .line 178
    .line 179
    move-object p1, v1

    .line 180
    :cond_9
    invoke-interface {p0, p1, p2}, Lcom/facebook/imagepipeline/producers/n;->c(Ljava/lang/Object;I)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 181
    .line 182
    .line 183
    :try_start_8
    invoke-static {v1}, LM1/a;->v(LM1/a;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 184
    .line 185
    .line 186
    invoke-static {}, LY2/b;->d()Z

    .line 187
    .line 188
    .line 189
    move-result p0

    .line 190
    if-eqz p0, :cond_b

    .line 191
    .line 192
    invoke-static {}, LY2/b;->b()V

    .line 193
    .line 194
    .line 195
    return-void

    .line 196
    :goto_4
    :try_start_9
    invoke-static {v1}, LM1/a;->v(LM1/a;)V

    .line 197
    .line 198
    .line 199
    throw p0

    .line 200
    :cond_a
    :goto_5
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/producers/t;->o()Lcom/facebook/imagepipeline/producers/n;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    invoke-interface {p0, p1, p2}, Lcom/facebook/imagepipeline/producers/n;->c(Ljava/lang/Object;I)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 205
    .line 206
    .line 207
    invoke-static {}, LY2/b;->d()Z

    .line 208
    .line 209
    .line 210
    move-result p0

    .line 211
    if-eqz p0, :cond_b

    .line 212
    .line 213
    invoke-static {}, LY2/b;->b()V

    .line 214
    .line 215
    .line 216
    :cond_b
    return-void

    .line 217
    :catchall_2
    move-exception p0

    .line 218
    invoke-static {}, LY2/b;->d()Z

    .line 219
    .line 220
    .line 221
    move-result p1

    .line 222
    if-eqz p1, :cond_c

    .line 223
    .line 224
    invoke-static {}, LY2/b;->b()V

    .line 225
    .line 226
    .line 227
    :cond_c
    throw p0
.end method
