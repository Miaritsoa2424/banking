using System;

namespace EpargneAPI.Models
{
    /// <summary>
    /// Attribut pour définir la précision des propriétés décimales
    /// </summary>
    [AttributeUsage(AttributeTargets.Property, AllowMultiple = false)]
    public class PrecisionAttribute : Attribute
    {
        public int Precision { get; }
        public int Scale { get; }

        public PrecisionAttribute(int precision, int scale)
        {
            Precision = precision;
            Scale = scale;
        }
    }
}
