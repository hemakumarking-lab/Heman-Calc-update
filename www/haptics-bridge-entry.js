import { Haptics, ImpactStyle } from '@capacitor/haptics';

window.HemanHaptics = {
  impact: async () => {
    try {
      await Haptics.impact({ style: ImpactStyle.Light });
      return true;
    } catch (error) {
      console.error('Haptic error:', error);
      return false;
    }
  },
  vibrate: async () => {
    try {
      await Haptics.vibrate({ duration: 50 });
      return true;
    } catch (error) {
      console.error('Vibration error:', error);
      return false;
    }
  }
};
