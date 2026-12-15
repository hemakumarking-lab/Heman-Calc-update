import { Haptics, ImpactStyle } from '@capacitor/haptics';

// Expose a small, explicit bridge for the calculator's non-bundled HTML UI.
window.HemanHaptics = {
  impact: async (style = 'LIGHT') => {
    const impactStyle = style === 'MEDIUM' ? ImpactStyle.Medium : ImpactStyle.Light;
    return Haptics.impact({ style: impactStyle });
  },
  vibrate: async (duration = 35) => Haptics.vibrate({ duration: Math.max(10, Number(duration) || 35) })
};
