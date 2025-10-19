using System;
using Microsoft.EntityFrameworkCore.Migrations;
using Npgsql.EntityFrameworkCore.PostgreSQL.Metadata;

#nullable disable

#pragma warning disable CA1814 // Prefer jagged arrays over multidimensional

namespace epargneAPI.Migrations
{
    /// <inheritdoc />
    public partial class InitialCreate : Migration
    {
        /// <inheritdoc />
        protected override void Up(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.CreateTable(
                name: "produit_epargne",
                columns: table => new
                {
                    id_produit = table.Column<int>(type: "integer", nullable: false)
                        .Annotation("Npgsql:ValueGenerationStrategy", NpgsqlValueGenerationStrategy.IdentityByDefaultColumn),
                    libelle = table.Column<string>(type: "character varying(100)", maxLength: 100, nullable: false),
                    description = table.Column<string>(type: "text", nullable: true),
                    duree_minimum = table.Column<int>(type: "integer", nullable: true),
                    montant_minimum = table.Column<decimal>(type: "numeric", nullable: true),
                    penalite_retrait_anticipe = table.Column<decimal>(type: "numeric", nullable: false)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_produit_epargne", x => x.id_produit);
                });

            migrationBuilder.CreateTable(
                name: "type_operation",
                columns: table => new
                {
                    id_type = table.Column<int>(type: "integer", nullable: false)
                        .Annotation("Npgsql:ValueGenerationStrategy", NpgsqlValueGenerationStrategy.IdentityByDefaultColumn),
                    code = table.Column<string>(type: "character varying(20)", maxLength: 20, nullable: false),
                    libelle = table.Column<string>(type: "character varying(100)", maxLength: 100, nullable: false)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_type_operation", x => x.id_type);
                });

            migrationBuilder.CreateTable(
                name: "compte_epargne",
                columns: table => new
                {
                    id_compte = table.Column<int>(type: "integer", nullable: false)
                        .Annotation("Npgsql:ValueGenerationStrategy", NpgsqlValueGenerationStrategy.IdentityByDefaultColumn),
                    numero_compte = table.Column<string>(type: "character varying(30)", maxLength: 30, nullable: false),
                    id_produit = table.Column<int>(type: "integer", nullable: false),
                    date_ouverture = table.Column<DateTime>(type: "timestamp with time zone", nullable: false),
                    solde = table.Column<decimal>(type: "numeric", nullable: false),
                    statut = table.Column<string>(type: "character varying(20)", maxLength: 20, nullable: false, defaultValue: "ACTIF")
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_compte_epargne", x => x.id_compte);
                    table.ForeignKey(
                        name: "FK_compte_epargne_produit_epargne_id_produit",
                        column: x => x.id_produit,
                        principalTable: "produit_epargne",
                        principalColumn: "id_produit",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "taux_epargne",
                columns: table => new
                {
                    id_taux = table.Column<int>(type: "integer", nullable: false)
                        .Annotation("Npgsql:ValueGenerationStrategy", NpgsqlValueGenerationStrategy.IdentityByDefaultColumn),
                    id_produit = table.Column<int>(type: "integer", nullable: false),
                    taux_interet = table.Column<decimal>(type: "numeric", nullable: false),
                    date_debut = table.Column<DateTime>(type: "timestamp with time zone", nullable: false),
                    date_fin = table.Column<DateTime>(type: "timestamp with time zone", nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_taux_epargne", x => x.id_taux);
                    table.ForeignKey(
                        name: "FK_taux_epargne_produit_epargne_id_produit",
                        column: x => x.id_produit,
                        principalTable: "produit_epargne",
                        principalColumn: "id_produit",
                        onDelete: ReferentialAction.Cascade);
                });

            migrationBuilder.CreateTable(
                name: "operation_epargne",
                columns: table => new
                {
                    id_operation = table.Column<int>(type: "integer", nullable: false)
                        .Annotation("Npgsql:ValueGenerationStrategy", NpgsqlValueGenerationStrategy.IdentityByDefaultColumn),
                    id_compte = table.Column<int>(type: "integer", nullable: false),
                    id_type = table.Column<int>(type: "integer", nullable: false),
                    montant = table.Column<decimal>(type: "numeric", nullable: false),
                    date_operation = table.Column<DateTime>(type: "timestamp with time zone", nullable: false),
                    reference_transaction = table.Column<string>(type: "character varying(50)", maxLength: 50, nullable: true),
                    description = table.Column<string>(type: "text", nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_operation_epargne", x => x.id_operation);
                    table.ForeignKey(
                        name: "FK_operation_epargne_compte_epargne_id_compte",
                        column: x => x.id_compte,
                        principalTable: "compte_epargne",
                        principalColumn: "id_compte",
                        onDelete: ReferentialAction.Cascade);
                    table.ForeignKey(
                        name: "FK_operation_epargne_type_operation_id_type",
                        column: x => x.id_type,
                        principalTable: "type_operation",
                        principalColumn: "id_type",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "interet_epargne",
                columns: table => new
                {
                    id_interet = table.Column<int>(type: "integer", nullable: false)
                        .Annotation("Npgsql:ValueGenerationStrategy", NpgsqlValueGenerationStrategy.IdentityByDefaultColumn),
                    id_compte = table.Column<int>(type: "integer", nullable: false),
                    montant_interet = table.Column<decimal>(type: "numeric", nullable: false),
                    periode = table.Column<DateTime>(type: "timestamp with time zone", nullable: false),
                    id_taux = table.Column<int>(type: "integer", nullable: false),
                    date_calcul = table.Column<DateTime>(type: "timestamp with time zone", nullable: false)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_interet_epargne", x => x.id_interet);
                    table.ForeignKey(
                        name: "FK_interet_epargne_compte_epargne_id_compte",
                        column: x => x.id_compte,
                        principalTable: "compte_epargne",
                        principalColumn: "id_compte",
                        onDelete: ReferentialAction.Cascade);
                    table.ForeignKey(
                        name: "FK_interet_epargne_taux_epargne_id_taux",
                        column: x => x.id_taux,
                        principalTable: "taux_epargne",
                        principalColumn: "id_taux",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.InsertData(
                table: "type_operation",
                columns: new[] { "id_type", "code", "libelle" },
                values: new object[,]
                {
                    { 1, "DEPOT", "Dépôt en compte" },
                    { 2, "RETRAIT", "Retrait en compte" },
                    { 3, "INTERET", "Intérêt crédité" },
                    { 4, "FRAIS", "Frais de gestion" }
                });

            migrationBuilder.CreateIndex(
                name: "IX_compte_epargne_id_produit",
                table: "compte_epargne",
                column: "id_produit");

            migrationBuilder.CreateIndex(
                name: "IX_interet_epargne_id_compte",
                table: "interet_epargne",
                column: "id_compte");

            migrationBuilder.CreateIndex(
                name: "IX_interet_epargne_id_taux",
                table: "interet_epargne",
                column: "id_taux");

            migrationBuilder.CreateIndex(
                name: "IX_operation_epargne_id_compte",
                table: "operation_epargne",
                column: "id_compte");

            migrationBuilder.CreateIndex(
                name: "IX_operation_epargne_id_type",
                table: "operation_epargne",
                column: "id_type");

            migrationBuilder.CreateIndex(
                name: "IX_taux_epargne_id_produit",
                table: "taux_epargne",
                column: "id_produit");
        }

        /// <inheritdoc />
        protected override void Down(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.DropTable(
                name: "interet_epargne");

            migrationBuilder.DropTable(
                name: "operation_epargne");

            migrationBuilder.DropTable(
                name: "taux_epargne");

            migrationBuilder.DropTable(
                name: "compte_epargne");

            migrationBuilder.DropTable(
                name: "type_operation");

            migrationBuilder.DropTable(
                name: "produit_epargne");
        }
    }
}
