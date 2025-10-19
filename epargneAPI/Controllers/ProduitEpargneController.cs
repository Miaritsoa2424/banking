using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using Microsoft.AspNetCore.Mvc;
using Microsoft.EntityFrameworkCore;
using EpargneAPI.Data;
using EpargneAPI.Models;

namespace EpargneAPI.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    public class ProduitEpargneController : ControllerBase
    {
        private readonly ApplicationDbContext _context;

        public ProduitEpargneController(ApplicationDbContext context)
        {
            _context = context;
        }

        // GET: api/ProduitEpargne
        [HttpGet]
        public async Task<ActionResult<IEnumerable<ProduitEpargne>>> GetProduitEpargnes()
        {
            return await _context.ProduitEpargnes.ToListAsync();
        }

        // GET: api/ProduitEpargne/5
        [HttpGet("{id}")]
        public async Task<ActionResult<ProduitEpargne>> GetProduitEpargne(int id)
        {
            var produitEpargne = await _context.ProduitEpargnes.FindAsync(id);

            if (produitEpargne == null)
            {
                return NotFound();
            }

            return produitEpargne;
        }

        // POST: api/ProduitEpargne
        [HttpPost]
        public async Task<ActionResult<ProduitEpargne>> PostProduitEpargne(ProduitEpargne produitEpargne)
        {
            _context.ProduitEpargnes.Add(produitEpargne);
            await _context.SaveChangesAsync();

            return CreatedAtAction(nameof(GetProduitEpargne), new { id = produitEpargne.IdProduit }, produitEpargne);
        }

        // PUT: api/ProduitEpargne/5
        [HttpPut("{id}")]
        public async Task<IActionResult> PutProduitEpargne(int id, ProduitEpargne produitEpargne)
        {
            if (id != produitEpargne.IdProduit)
            {
                return BadRequest();
            }

            _context.Entry(produitEpargne).State = EntityState.Modified;

            try
            {
                await _context.SaveChangesAsync();
            }
            catch (DbUpdateConcurrencyException)
            {
                if (!ProduitEpargneExists(id))
                {
                    return NotFound();
                }
                else
                {
                    throw;
                }
            }

            return NoContent();
        }

        // DELETE: api/ProduitEpargne/5
        [HttpDelete("{id}")]
        public async Task<IActionResult> DeleteProduitEpargne(int id)
        {
            var produitEpargne = await _context.ProduitEpargnes.FindAsync(id);
            if (produitEpargne == null)
            {
                return NotFound();
            }

            _context.ProduitEpargnes.Remove(produitEpargne);
            await _context.SaveChangesAsync();

            return NoContent();
        }

        private bool ProduitEpargneExists(int id)
        {
            return _context.ProduitEpargnes.Any(e => e.IdProduit == id);
        }
    }
}
